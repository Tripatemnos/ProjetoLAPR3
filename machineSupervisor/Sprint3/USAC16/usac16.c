#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <termios.h>

void manage_machine_and_show_state(Machine **machines, int *count, int serialPort);

int main() {
    Machine *machines = NULL;
    int count = 0;
    int serialPort = open("/dev/ttyS0", O_RDWR | O_NOCTTY | O_NDELAY);

    if (serialPort == -1) {
        perror("Failed to open serial port");
        return 1;
    }

    manage_machine_and_show_state(&machines, &count, serialPort);

    close(serialPort);
    return 0;
}

void manage_machine_and_show_state(Machine **machines, int *count, int serialPort) {
    if (*machines == NULL || *count <= 0) {
        printf("Warning: No machines have been registered.");
        return;
    }

    int selectedMachineId;
    printf("Enter the ID of the machine you want to manage: ");
    if (scanf("%d", &selectedMachineId) != 1) {
        printf("Error: Invalid input detected.");
        return;
    }

    Machine *selectedMachine = NULL;
    for (int i = 0; i < *count; i++) {
        if ((*machines)[i].id == selectedMachineId) {
            selectedMachine = &((*machines)[i]);
            break;
        }
    }

    if (selectedMachine == NULL) {
        printf("Error: No machine found with ID %d.\n", selectedMachineId);
        return;
    }

    printf("\nMachine Selected: %s\n", selectedMachine->name);
    printf("Current Status: %s\n", selectedMachine->state);

    char command[64];
    snprintf(command, sizeof(command), "STATE,%d,%s\n", selectedMachine->id, selectedMachine->state);
    sendCommand(serialPort, command);
    printf("Command '%s' sent to the device.\n", command);

    sleep(2);
    printf("Machine '%s' status displayed for 2 seconds.\n", selectedMachine->name);

    if (strcmp(selectedMachine->state, "ON") == 0) {
        sendCommand(serialPort, "ON\n");
        printf("LED turned on.\n");
        sleep(2);
        sendCommand(serialPort, "OFF\n");
        printf("LED switched off after 2 seconds.\n");
    } else if (strcmp(selectedMachine->state, "OFF") == 0) {
        sendCommand(serialPort, "OFF\n");
        printf("LED is now off.\n");
        sleep(2);
        sendCommand(serialPort, "ON\n");
        printf("LED reactivated after 2 seconds.\n");
    } else if (strcmp(selectedMachine->state, "OP") == 0) {
        for (int i = 0; i < 8; i++) {
            sendCommand(serialPort, "ON\n");
            usleep(250000);
            sendCommand(serialPort, "OFF\n");
            usleep(250000);
        }
        printf("LED blinking for 2 seconds.\n");
    }
}
