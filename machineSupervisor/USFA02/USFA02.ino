#include "DHT.h"
#include <arduino-timer.h>

#define DHTPIN 16
#define DHTTYPE DHT11
#define DATA_LENGTH 100
#define TYPE_NAME_LENGTH 30
#define UNIT_NAME_LENGTH 30
#define TOGGLE_LED_PERIOD 1000 //miliseconds
#define SENSOR_READ_PERIOD 15000

#define HUMIDITY_SENSOR_PERIOD 2000
#define TEMPERATURE_SENSOR_PERIOD 2000

#define HUMIDITY_SENSOR_ID 1
#define TEMPERATURE_SENSOR_ID 2

#define TEMP_LED_PIN 8 // number of the GP of the RaspBerry
#define HUMID_LED_PIN 12

#define TEMP_THRESHOLD 5.0 //max value that the temperature can go up
#define HUMID_THRESHOLD 5.0 //max value that the humidity can go up

char sensor_types[][TYPE_NAME_LENGTH] = {
  "atmospheric_humidity",
  "atmospheric_temperature"
};

enum sensor_type {
  ATMOSPHERIC_HUMIDITY = 0,
  ATMOSPHERIC_TEMPERATURE
};

char sensor_units[][UNIT_NAME_LENGTH] = {
  "percentage",
  "celsius",
};

enum sensor_unit {
  PERCENTAGE = 0,
  CELSIUS,
};

DHT dht(DHTPIN, DHTTYPE);
auto timer = timer_create_default(); // create a timer with default settings

float initialTemperature;
float initialHumidity;

//Function to keep the built-in LED blinking
bool toggle_led(void *) {
  digitalWrite(LED_BUILTIN, !digitalRead(LED_BUILTIN)); // toggle the LED
  return true; // keep timer active
}

bool firstRun = true; // Track if it's the first execution of read_sensor_data()

// Flags for threshold conditions
bool tempThresholdActive = false;
bool humidThresholdActive = false;

// Function to handle threshold messages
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


bool read_sensor_data(void *) {
  float humidity = dht.readHumidity();
  float temperature = dht.readTemperature();
  unsigned long currentTime = millis();

  // If the sensor data is valid
  if (!isnan(humidity) && !isnan(temperature)) {
    if (firstRun) {
      // Store the first valid readings as initial values
      initialHumidity = humidity;
      initialTemperature = temperature;

      // Print the initial values
      Serial.print("Initial Temperature: ");
      Serial.print(initialTemperature);
      Serial.print(" °C, Initial Humidity: ");
      Serial.print(initialHumidity);
      Serial.println(" %");
      Serial.print("\n");
      
      firstRun = false; // Reset the flag after first execution
    }

    // Send data
    send_data(HUMIDITY_SENSOR_ID, ATMOSPHERIC_HUMIDITY, humidity, PERCENTAGE, currentTime);
    send_data(TEMPERATURE_SENSOR_ID, ATMOSPHERIC_TEMPERATURE, temperature, CELSIUS, currentTime);

    // Check and handle humidity threshold
    handle_threshold(humidity, initialHumidity + HUMID_THRESHOLD, humidThresholdActive, HUMID_LED_PIN, "humidity", "percentage", currentTime);
    // Check and handle temperature threshold
    handle_threshold(temperature, initialTemperature + TEMP_THRESHOLD, tempThresholdActive, TEMP_LED_PIN, "temperature", "celsius", currentTime);

    // Handle LEDs
    digitalWrite(HUMID_LED_PIN, humidity > initialHumidity + HUMID_THRESHOLD ? HIGH : LOW);
    digitalWrite(TEMP_LED_PIN, temperature > initialTemperature + TEMP_THRESHOLD ? HIGH : LOW);
  }
  return true; // Keep the timer active
}

void send_data(int id, sensor_type t, float r, sensor_unit u, unsigned long m){
  char buffer[DATA_LENGTH];
  snprintf(buffer, DATA_LENGTH- 1, "sensor_id:%d#type:%s#value:%.2f#unit:%s#time:%lu", id,sensor_types[t],r, sensor_units[u], m);
  Serial.println(buffer);
}

// the setup function runs once when you press reset or power the board
void setup() {
  // initialize digital pin LED_BUILTIN, TEMP_LED and HUMID_LED as an output.
  pinMode(LED_BUILTIN, OUTPUT);
  pinMode(TEMP_LED_PIN, OUTPUT);
  pinMode(HUMID_LED_PIN, OUTPUT);

  Serial.begin(9600);
  dht.begin();

  timer.every(TOGGLE_LED_PERIOD, toggle_led);
  timer.every(SENSOR_READ_PERIOD, read_sensor_data);
}

// the loop function runs over and over again forever
void loop() {
  timer.tick(); // tick the timer
}