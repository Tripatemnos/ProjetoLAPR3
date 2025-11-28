#include <stdio.h>
#include <string.h>

#define BUFFER_SIZE 5 // Maximum size of the circular queue

// Machine structure
typedef struct {
    int id;            // Unique identifier
    char name[50];     // Machine name
    char state[20];    // State: "ON", "OFF", "OPERATIONAL"
} Machine;

// Queue-related global variables
int buffer[BUFFER_SIZE];   // Circular buffer for storing machine IDs
int head = 0;              // Head pointer
int tail = 0;              // Tail pointer

// Prototypes for assembly functions
extern int enqueue_value(int *buffer, int *head, int *tail, int max_size, int value);
extern int dequeue_value(int *buffer, int *tail, int *head, int *value);

// Array to store machine details
Machine machines[BUFFER_SIZE]; // Matches the buffer size
int machine_count = 0;         // Tracks the number of active machines

// Add a machine
int addMachine(int id, const char *name, const char *state) {
    if (machine_count >= BUFFER_SIZE) {
        printf("Error: Maximum machine capacity reached.\n");
        return 0;
    }

    // Check if the machine ID already exists
    for (int i = 0; i < machine_count; i++) {
        if (machines[i].id == id) {
            printf("Error: Machine with ID %d already exists.\n", id);
            return 0;
        }
    }

    // Enqueue the machine ID
    if (!enqueue_value(buffer, &head, &tail, BUFFER_SIZE, id)) {
        printf("Error: Failed to add machine to the queue.\n");
        return 0;
    }

    // Add machine details
    machines[machine_count].id = id;
    strcpy(machines[machine_count].name, name);
    strcpy(machines[machine_count].state, state);
    machine_count++;

    printf("Machine %d added successfully.\n", id);
    return 1;
}

// Remove a machine
int removeMachine(int id) {
    int value;

    // Search for the machine in the array
    for (int i = 0; i < machine_count; i++) {
        if (machines[i].id == id) {
            // Check if the machine is operational
            if (strcmp(machines[i].state, "OPERATIONAL") == 0) {
                printf("Error: Machine %d is operational and cannot be removed.\n", id);
                return 0;
            }

            // Dequeue the machine ID
            if (!dequeue_value(buffer, &tail, &head, &value)) {
                printf("Error: Failed to remove machine from the queue.\n");
                return 0;
            }

            // Remove machine details
            for (int j = i; j < machine_count - 1; j++) {
                machines[j] = machines[j + 1];
            }
            machine_count--;

            printf("Machine %d removed successfully.\n", id);
            return 1;
        }
    }

    printf("Error: Machine with ID %d not found.\n", id);
    return 0;
}

// Get the status of a machine
void getMachineStatus(int id) {
    for (int i = 0; i < machine_count; i++) {
        if (machines[i].id == id) {
            printf("Machine ID: %d, Name: %s, State: %s\n",
                   machines[i].id,
                   machines[i].name,
                   machines[i].state);
            return;
        }
    }
    printf("Error: Machine with ID %d not found.\n", id);
}

// Display all machines
void displayMachines() {
    if (machine_count == 0) {
        printf("No machines on the plant floor.\n");
        return;
    }

    printf("Machines on the plant floor:\n");
    for (int i = 0; i < machine_count; i++) {
        printf("ID: %d, Name: %s, State: %s\n",
               machines[i].id,
               machines[i].name,
               machines[i].state);
    }
}

int main() {
    // Example usage
    addMachine(1, "Drill", "ON");
    addMachine(2, "Cutter", "OFF");
    addMachine(3, "Assembler", "OPERATIONAL");

    displayMachines();

    getMachineStatus(2);

    removeMachine(3); // Should fail (operational)
    removeMachine(2); // Should succeed

    displayMachines();

    return 0;
}
