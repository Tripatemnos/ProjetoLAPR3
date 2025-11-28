#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#define MAX_MACHINES 100
#define MAX_NAME_LEN 50
#define LINE_BUFFER_SIZE 200

// Structure to hold machine configuration
typedef struct {
    int identifier;
    char name[MAX_NAME_LEN];
    float temp_min;
    float temp_max;
    float humidity_min;
    float humidity_max;
    int buffer_length;
    int median_window;
} MachineConfig;

extern int extract_data(const char *str, int field_index, char *output);

int parse_machine_config(char *line, MachineConfig *machine, int line_no) {
    char buffer[LINE_BUFFER_SIZE];
    int field_count = 0;

    // Parse identifier (field 0)
    if (extract_data(line, 0, buffer)) {
        machine->identifier = atoi(buffer);
        field_count++;
    }

    // Parse name (field 1)
    if (extract_data(line, 1, buffer)) {
        strncpy(machine->name, buffer, MAX_NAME_LEN);
        field_count++;
    }

    // Parse temperature minimum (field 2)
    if (extract_data(line, 2, buffer)) {
        machine->temp_min = atof(buffer);
        field_count++;
    }

    // Parse temperature maximum (field 3)
    if (extract_data(line, 3, buffer)) {
        machine->temp_max = atof(buffer);
        field_count++;
    }

    // Parse humidity minimum (field 4)
    if (extract_data(line, 4, buffer)) {
        machine->humidity_min = atof(buffer);
        field_count++;
    }

    // Parse humidity maximum (field 5)
    if (extract_data(line, 5, buffer)) {
        machine->humidity_max = atof(buffer);
        field_count++;
    }

    // Parse circular buffer length (field 6)
    if (extract_data(line, 6, buffer)) {
        machine->buffer_length = atoi(buffer);
        field_count++;
    }

    // Parse moving median window length (field 7)
    if (extract_data(line, 7, buffer)) {
        machine->median_window = atoi(buffer);
        field_count++;
    }

    // Validate the number of fields
    if (field_count != 8) {
        fprintf(stderr, "Error on line %d: Incorrect number of fields (expected 8, got %d).\n", line_no, field_count);
        return 0; // Invalid line
    }

    // Validate temperature and humidity ranges
    if (machine->temp_min >= machine->temp_max) {
        fprintf(stderr, "Error on line %d: Temp min must be less than temp max.\n", line_no);
        return 0;
    }

    if (machine->humidity_min >= machine->humidity_max) {
        fprintf(stderr, "Error on line %d: Humidity min must be less than humidity max.\n", line_no);
        return 0;
    }

    return 1; // Valid line
}

// Function to load machine configurations from a file
int load_machine_configs(const char *file_path, MachineConfig *machines, int *machine_count) {
    FILE *file = fopen(file_path, "r");
    if (!file) {
        perror("Failed to open file");
        return 0;
    }

    char line[LINE_BUFFER_SIZE];
    int line_no = 0;

    while (fgets(line, sizeof(line), file)) {
        line_no++;

        // Remove trailing newline
        line[strcspn(line, "\n")] = 0;

        // Parse and validate the line
        if (parse_machine_config(line, &machines[*machine_count], line_no)) {
            (*machine_count)++;
        }

        // Check for overflow
        if (*machine_count >= MAX_MACHINES) {
            fprintf(stderr, "Error: Maximum number of machines (%d) exceeded.\n", MAX_MACHINES);
            break;
        }
    }

    fclose(file);
    return 1; // Successfully loaded configurations
}

// Function to display all machine configurations
void display_machine_configs(MachineConfig *machines, int machine_count) {
    printf("Loaded Machine Configurations:\n");
    for (int i = 0; i < machine_count; i++) {
        printf("Machine %d:\n", i + 1);
        printf("  Identifier: %d\n", machines[i].identifier);
        printf("  Name: %s\n", machines[i].name);
        printf("  Temperature Range: %.2f - %.2f\n", machines[i].temp_min, machines[i].temp_max);
        printf("  Humidity Range: %.2f - %.2f\n", machines[i].humidity_min, machines[i].humidity_max);
        printf("  Circular Buffer Length: %d\n", machines[i].buffer_length);
        printf("  Median Window Length: %d\n", machines[i].median_window);
        printf("\n");
    }
}

#define MAX_STATE_LEN 10
#define MAX_OP_NAME_LEN 50
#define TIMESTAMP_LEN 20

// Structure to represent an operation
typedef struct {
    char state[MAX_STATE_LEN];
    char operation_name[MAX_OP_NAME_LEN];
    int operation_number;
    char timestamp[TIMESTAMP_LEN];
    float temperature;
    float humidity;
} Operation;

// Function to get the current timestamp in "YYYY-MM-DD HH:MM:SS" format
void get_current_timestamp(char *buffer, size_t size) {
    time_t now = time(NULL);
    struct tm *t = localtime(&now);
    snprintf(buffer, size, "%04d-%02d-%02d %02d:%02d:%02d",
             t->tm_year + 1900, t->tm_mon + 1, t->tm_mday,
             t->tm_hour, t->tm_min, t->tm_sec);
}

// Function to create a CSV file for a specific machine
void create_operations_csv(const char *file_name, Operation *operations, int num_operations) {
    FILE *file = fopen(file_name, "w");
    if (!file) {
        perror("Failed to open file");
        return;
    }

    // Write CSV header
    fprintf(file, "State,Operation Designation,Operation Number,Timestamp,Temperature,Humidity\n");

    // Write each operation as a row
    for (int i = 0; i < num_operations; i++) {
        fprintf(file, "%s,%s,%d,%s,%.2f,%.2f\n",
                operations[i].state,
                operations[i].operation_name,
                operations[i].operation_number,
                operations[i].timestamp,
                operations[i].temperature,
                operations[i].humidity);
    }

    fclose(file);
    printf("CSV file '%s' created successfully.\n", file_name);
}

int main() {
    MachineConfig machines[MAX_MACHINES];
    int machine_count = 0;
    char config_file[LINE_BUFFER_SIZE];

    while (1) {
        printf("\nMenu:\n");
        printf("1. Load config from file\n");
        printf("2. Export operations to CSV\n");
        printf("3. Exit\n");
        printf("Choose an option: ");

        int choice;
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                printf("Enter the configuration file name: ");
                scanf("%s", config_file);
                if (load_machine_configs(config_file, machines, &machine_count)) {
                    display_machine_configs(machines, machine_count);
                } else {
                    fprintf(stderr, "Failed to load machine configurations.\n");
                }
                break;

            case 2: {
                Operation operations[] = {
                    {"OP", "Cutting", 15, "", 25.0, 60.0},
                    {"ON", "Drilling", 12, "", 23.5, 55.0},
                    {"OFF", "Polishing", 8, "", 26.0, 65.0},
                };

                for (int i = 0; i < sizeof(operations) / sizeof(operations[0]); i++) {
                    get_current_timestamp(operations[i].timestamp, sizeof(operations[i].timestamp));
                }

                char csv_file[LINE_BUFFER_SIZE];
                printf("Enter the CSV file name to export: ");
                scanf("%s", csv_file);

                create_operations_csv(csv_file, operations, sizeof(operations) / sizeof(operations[0]));
                break;
            }

            case 3:
                printf("Exiting program.\n");
                return 0;

            default:
                printf("Invalid option. Please try again.\n");
        }
    }

    return 0;
}
