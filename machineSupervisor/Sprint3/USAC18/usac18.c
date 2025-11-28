#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <termios.h>

// Function prototypes
int initializeSerialPort(const char* portName);
void monitorSensorData(int serialPort, float thresholdTemp, float thresholdHum);

int main() {
    printf("8 - Start monitoring temperature and humidity\n");

    int serialPort = initializeSerialPort("/dev/ttyS0");
    if (serialPort != -1) {
        monitorSensorData(serialPort, 30.0, 70.0);
        close(serialPort);
    }

    return 0;
}

int initializeSerialPort(const char* portName) {
    int serialPort = open(portName, O_RDWR | O_NOCTTY | O_NDELAY);
    if (serialPort == -1) {
        perror("Error opening serial port");
        return -1;
    }

    struct termios options;
    tcgetattr(serialPort, &options);

    cfsetispeed(&options, B9600);
    cfsetospeed(&options, B9600);

    options.c_cflag |= (CLOCAL | CREAD);
    options.c_cflag &= ~CSIZE;
    options.c_cflag |= CS8;
    options.c_cflag &= ~PARENB;
    options.c_cflag &= ~CSTOPB;
    options.c_cflag &= ~CRTSCTS;

    options.c_lflag &= ~(ICANON | ECHO | ECHOE | ISIG);
    options.c_iflag &= ~(IXON | IXOFF | IXANY);
    options.c_oflag &= ~OPOST;

    tcsetattr(serialPort, TCSANOW, &options);
    return serialPort;
}

void monitorSensorData(int serialPort, float thresholdTemp, float thresholdHum) {
    char buffer[1024] = {0};
    int bytesRead;
    char temp[32] = {0};
    char hum[32] = {0};

    while (1) {
        bytesRead = read(serialPort, buffer + strlen(buffer), sizeof(buffer) - strlen(buffer) - 1);

        if (bytesRead > 0) {
            buffer[bytesRead + strlen(buffer)] = '\0';

            if (strstr(buffer, "TEMP&unit:celsius&value:") && strstr(buffer, "HUM&unit:percentage&value:")) {
                char* lastData = strrchr(buffer, 'T');
                if (lastData && sscanf(lastData, "TEMP&unit:celsius&value:%31[^#]#HUM&unit:percentage&value:%31s", temp, hum) == 2) {
                    float currentTemp = atof(temp);
                    float currentHum = atof(hum);

                    printf("Temperature: %.2f°C Humidity: %.2f%%\n", currentTemp, currentHum);

                    if (currentTemp > thresholdTemp || currentTemp < -thresholdTemp) {
                        printf("Alert: Temperature out of bounds!\n");
                    }
                    if (currentHum > thresholdHum || currentHum < -thresholdHum) {
                        printf("Alert: Humidity out of bounds!\n");
                    }
                }
            }
        }
        sleep(5);
    }
}