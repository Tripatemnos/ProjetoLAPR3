#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <fcntl.h>
#include <termios.h>

// Function prototypes
int setupSerialPort(const char* portName);
void transmitCommand(int serialPort, const char* command);
void fetchSensorData(int serialPort);

int main() {
    printf("1 - Send ON command (turn on status LED)\n");
    printf("2 - Send OFF command (turn off all LEDs)\n");
    printf("3 - Send OP command (manually set binary LEDs)\n");
    printf("4 - Read sensor data (Temperature and Humidity)\n");

    // Example usage
    int serialPort = setupSerialPort("/dev/ttyS0");
    if (serialPort != -1) {
        transmitCommand(serialPort, "ON");
        fetchSensorData(serialPort);
        close(serialPort);
    }

    return 0;
}

int setupSerialPort(const char* portName) {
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

void transmitCommand(int serialPort, const char* command) {
    write(serialPort, command, strlen(command));
}

void fetchSensorData(int serialPort) {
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
                    printf("Temperature: %s°C Humidity: %s%%\n", temp, hum);
                    return;
                }
            }
        } else if (bytesRead == 0) {
            printf("No valid response received. Retrying...\n");
            usleep(500000);
        } else {
            perror("Error reading from serial port");
            break;
        }
    }
}