#include "DHT.h"
#include <arduino-timer.h>

#define DHTPIN 28
#define DHTTYPE DHT11
#define DATA_LENGTH 100
#define TYPE_NAME_LENGTH 30
#define UNIT_NAME_LENGTH 30
#define TOGGLE_LED_PERIOD 1000 // milisegundos
#define SENSOR_READ_PERIOD 2000
#define TOGGLE_BINARY_LED_PERIOD 1000

#define HUMIDITY_SENSOR_PERIOD 2000
#define TEMPERATURE_SENSOR_PERIOD 2000

#define HUMIDITY_SENSOR_ID 1
#define TEMPERATURE_SENSOR_ID 2

#define TEMP_LED_PIN 18 // numero da entrada GP do raspberry
#define HUMID_LED_PIN 19

#define TEMP_THRESHOLD 5.0 // valor max adicional que a temperatura pode atingir
#define HUMID_THRESHOLD 5.0 // valor max adicional que a humidade pode atingir
#define GAS_THRESHOLD 2.0
#define RAPID_CHANGE_THRESHOLD 30.0

#define BINARY_LED_1_PIN 8
#define BINARY_LED_2_PIN 7
#define BINARY_LED_3_PIN 6
#define BINARY_LED_4_PIN 5
#define BINARY_LED_5_PIN 4

#define MQ2_PIN 26
#define FAN_EXHAUST_PIN 21
#define FAN_VENTILATION_PIN 20


// guarda os valores iniciais lidos
float initialTemperature;
float initialHumidity;
float initialGasValue;
int contador = 0;

float temperaturePerMinute = 0;
float humidityPerMinute = 0;
float gasPerMinute = 0;
float lastMinuteTempMedian = 0;
float lastMinuteGasMedian = 0;
float lastMinuteHumMedian = 0;

// status da maquina
bool readyToOperate = false;
bool operating = false;

// Flags de condição para os limites
bool tempThresholdActive = false;
bool humidThresholdActive = false;
bool gasThresholdActive = false;
bool fansOperating = false;

// Flaga de verificação para saber se é a primeira leitura
bool firstRun = true;

// define os nomes dos tipos dos sensores
char sensor_types[][TYPE_NAME_LENGTH] = {
  "HUM",
  "TEMP",
  "GAS"
};

// instancia os tipos dos sensores
enum sensor_type {
  HUM = 0,
  TEMP,
  
};

// define os nomes dos tipos de variáveis dos valores lidos
char sensor_units[][UNIT_NAME_LENGTH] = {
  "percentage",
  "celsius",
};

// instancia os tipos de variável
enum sensor_unit {
  PERCENTAGE = 0,
  CELSIUS,
};

// instacia o sensor e o timer
DHT dht(DHTPIN, DHTTYPE);
auto timer = timer_create_default();

//define o estado do BUILT-IN LED
bool toggleBuiltInLed(void *) {
  if (readyToOperate){
    if (operating){
      digitalWrite(LED_BUILTIN, !digitalRead(LED_BUILTIN));
    }
    digitalWrite(LED_BUILTIN, HIGH);

  } else {
    digitalWrite(LED_BUILTIN, LOW);
  }
  return true; // keep timer active
}


// menssagem dos  limites
void handle_threshold(float value, float threshold, bool &thresholdActive, int ledPin, const char *type, const char *unit, unsigned long currentTime) {
  if (value > threshold) {
    if (!thresholdActive) {
      thresholdActive = true; // Activate the flag
      // Print and log message when threshold is exceeded
      Serial.print("\n");
      Serial.print("\n");
      Serial.print("The ");
      Serial.print(type);
      Serial.print(" threshold was hit. Threshold: ");
      Serial.print(threshold);
      Serial.print(" ");
      Serial.print(unit);
      Serial.print(". Value registered: ");
      Serial.print(value);
      Serial.print(" ");
      Serial.print(unit);
      Serial.print(". Event Time: ");
      Serial.print(currentTime);
      Serial.print(" ms");
      Serial.print("\n");
      Serial.print("\n");
    }

  } else if (thresholdActive) {
    thresholdActive = false; // Deactivate the flag
    // Print and log message when threshold returns to normal
    Serial.print("\n");
    Serial.print("\n");
    Serial.print("The ");
    Serial.print(type);
    Serial.print(" threshold was cleared. Threshold: ");
    Serial.print(threshold);
    Serial.print(" ");
    Serial.print(unit);
    Serial.print(". Value registered: ");
    Serial.print(value);
    Serial.print(" ");
    Serial.print(unit);
    Serial.print(". Event Time: ");
    Serial.print(currentTime);
    Serial.print(" ms");
    Serial.print("\n");
    Serial.print("\n");
  }
}



void handleFans(float temperature, float humidity, float gasValue) {
        // Check temperature threshold
        if (temperature > initialTemperature + TEMP_THRESHOLD) {
            digitalWrite(FAN_EXHAUST_PIN, HIGH);
            delay(5000);
            digitalWrite(FAN_EXHAUST_PIN, LOW);

            digitalWrite(FAN_VENTILATION_PIN, HIGH);
            delay(5000);
            digitalWrite(FAN_VENTILATION_PIN, LOW);
        }

        // Check humidity threshold
        if (humidity > initialHumidity + HUMID_THRESHOLD) {
            Serial.print(". Value registered: ");
            digitalWrite(FAN_VENTILATION_PIN, HIGH);
            delay(10000);
            digitalWrite(FAN_VENTILATION_PIN, LOW);

            digitalWrite(FAN_EXHAUST_PIN, HIGH);
            delay(10000);
            digitalWrite(FAN_EXHAUST_PIN, LOW);
        }

        // Check gas threshold
        if (gasValue > initialGasValue + GAS_THRESHOLD) {
            digitalWrite(FAN_EXHAUST_PIN, HIGH);
            digitalWrite(FAN_VENTILATION_PIN, HIGH);
            delay(10000);
            digitalWrite(FAN_EXHAUST_PIN, LOW);
            digitalWrite(FAN_VENTILATION_PIN, LOW);
        }
}



void suddenChange(int contador, float temperature, float humidity, float gas){
  float temperatureMedian = temperature/contador;
  float humidityMedian = humidity/contador;
  float gasMedian = gas/contador;
  if(temperatureMedian > lastMinuteTempMedian*1.3 || humidityMedian > lastMinuteHumMedian*1.3 || gasMedian > lastMinuteGasMedian*1.3){
      digitalWrite(FAN_EXHAUST_PIN, HIGH);
      digitalWrite(FAN_VENTILATION_PIN, HIGH);
      delay(10000);
      digitalWrite(FAN_EXHAUST_PIN, LOW);
      digitalWrite(FAN_VENTILATION_PIN, LOW);
  }
  lastMinuteTempMedian = temperatureMedian;
  lastMinuteHumMedian = humidityMedian;
  lastMinuteGasMedian = gasMedian;
  contador = 0;
}

unsigned long checkupTime= 60000;

bool read_sensor_data(void *) {
  contador += 1;

  float humidity = dht.readHumidity();
  float temperature = dht.readTemperature();
  float gasValue = analogRead(MQ2_PIN) * (5.0 / 1023.0); 
  unsigned long currentTime = millis();
  temperaturePerMinute += temperature;
  humidityPerMinute += humidity ;
  gasPerMinute += gasValue;

  // If the sensor data is valid
  if (!isnan(humidity) && !isnan(temperature) && !isnan(gasValue)) {
    if (firstRun) {
      // Store the first valid readings as initial values
      initialHumidity = humidity;
      initialTemperature = temperature;
      initialGasValue = gasValue;
      lastMinuteGasMedian = gasValue;
      lastMinuteTempMedian = temperature;
      lastMinuteHumMedian = humidity;

      //Print the initial values
      Serial.print("Initial Temperature: ");
      Serial.print(initialTemperature);
      Serial.print(" °C, Initial Humidity: ");
      Serial.print(initialHumidity);
      Serial.println(" %");
      Serial.print("\n");

      firstRun = false; // Reset the flag after first execution
    }

    // Send data
    send_data(TEMP, HUM, temperature, humidity, CELSIUS, PERCENTAGE, millis());

    // Check and handle humidity threshold
    handle_threshold(humidity, initialHumidity + HUMID_THRESHOLD, humidThresholdActive, HUMID_LED_PIN, "humidity", "percentage", currentTime);
    // Check and handle temperature threshold
    handle_threshold(temperature, initialTemperature + TEMP_THRESHOLD, tempThresholdActive, TEMP_LED_PIN, "temperature", "celsius", currentTime);

    // Handle LEDs
    digitalWrite(HUMID_LED_PIN, humidity > initialHumidity + HUMID_THRESHOLD ? HIGH : LOW);
    digitalWrite(TEMP_LED_PIN, temperature > initialTemperature + TEMP_THRESHOLD ? HIGH : LOW);

    if(currentTime == checkupTime){
        suddenChange(contador, temperaturePerMinute, humidityPerMinute, gasPerMinute);
        checkupTime += 60000;
        temperaturePerMinute = 0;
        humidityPerMinute = 0 ;
        gasPerMinute = 0;
    }

    handleFans(temperature, humidity, gasValue);
  }
  return true; // Keep the timer active
}

void send_data(sensor_type tempName, sensor_type humName, float readTemp, float readHum, sensor_unit tempUnit, sensor_unit humUnit, long m){
  char buffer[DATA_LENGTH];
  snprintf(buffer, DATA_LENGTH- 1, "%s  value: %2.f , unit: %s | %s  value: %2.f , unit: %s    time:%lu", sensor_types[tempName],sensor_units[tempUnit],readTemp, sensor_types[humName],sensor_units[humUnit],readHum, m);
  Serial.println(buffer);

}

// the setup function runs once when you press reset or power the board
void setup() {
  // initialize digital pin LED_BUILTIN, TEMP_LED and HUMID_LED as an output.
  pinMode(LED_BUILTIN, OUTPUT);
  pinMode(TEMP_LED_PIN, OUTPUT);
  pinMode(HUMID_LED_PIN, OUTPUT);
  pinMode(BINARY_LED_1_PIN, OUTPUT);
  pinMode(BINARY_LED_2_PIN, OUTPUT);
  pinMode(BINARY_LED_3_PIN, OUTPUT);
  pinMode(BINARY_LED_4_PIN, OUTPUT);
  pinMode(BINARY_LED_5_PIN, OUTPUT);

  pinMode(FAN_EXHAUST_PIN, OUTPUT);
  pinMode(FAN_VENTILATION_PIN, OUTPUT);

  digitalWrite(FAN_EXHAUST_PIN, LOW);
  digitalWrite(FAN_VENTILATION_PIN, LOW);

  digitalWrite(BINARY_LED_1_PIN, LOW);
  digitalWrite(BINARY_LED_2_PIN, LOW);
  digitalWrite(BINARY_LED_3_PIN, LOW);
  digitalWrite(BINARY_LED_4_PIN, LOW);
  digitalWrite(BINARY_LED_5_PIN, LOW);

  Serial.begin(9600);
  dht.begin();

  timer.every(TOGGLE_LED_PERIOD, toggleBuiltInLed);
  timer.every(SENSOR_READ_PERIOD, read_sensor_data);
}

// the loop function runs over and over again forever
void loop() {
  timer.tick(); // tick the timer
}