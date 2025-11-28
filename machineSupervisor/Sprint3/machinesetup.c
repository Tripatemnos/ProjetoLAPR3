#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#define MAX_MACHINES 100
#define MAX_NAME_LEN 50
#define LINE_BUFFER_SIZE 200
#define MAX_STATE_LEN 10
#define MAX_OP_NAME_LEN 50
#define TIMESTAMP_LEN 20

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

// Structure to represent an operation
typedef struct {
    char state[MAX_STATE_LEN];
    char operation_name[MAX_OP_NAME_LEN];
    int operation_number;
    char timestamp[TIMESTAMP_LEN];
    float temperature;
    float humidity;
} Operation;

// Function to parse a single line of configuration
int parse_machine_config(char *line, MachineConfig *machine, int line_no) {
    char *token;
    int field_count = 0;

    // Parse identifier
    token = strtok(line, ",");
    if (token) {
        machine->identifier = atoi(token);
        field_count++;
    }

    // Parse name
    token = strtok(NULL, ",");
    if (token) {
        strncpy(machine->name, token, MAX_NAME_LEN);
        field_count++;
    }

    // Parse temperature minimum
    token = strtok(NULL, ",");
    if (token) {
        machine->temp_min = atof(token);
        field_count++;
    }

    // Parse temperature maximum
    token = strtok(NULL, ",");
    if (token) {
        machine->temp_max = atof(token);
        field_count++;
    }

    // Parse humidity minimum
    token = strtok(NULL, ",");
    if (token) {
        machine->humidity_min = atof(token);
        field_count++;
    }

    // Parse humidity maximum
    token = strtok(NULL, ",");
    if (token) {
        machine->humidity_max = atof(token);
        field_count++;
    }

    // Parse circular buffer length
    token = strtok(NULL, ",");
    if (token) {
        machine->buffer_length = atoi(token);
        field_count++;
    }

    // Parse moving median window length
    token = strtok(NULL, ",");
    if (token) {
        machine->median_window = atoi(token);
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






// Função para adicionar uma nova máquina
void addMachine() {
    if (machine_count >= machine_capacity) {
        resizeMachines();
    }

    Machine new_machine;
    for (int i = 0; i < MAX_OPERATIONS; i++) {
        new_machine.operation_ids[i] = -1;
    }
    new_machine.operation_count = 0;

    printf("Digite o ID da nova máquina: ");
    scanf("%d", &new_machine.id);
    clearInputBuffer();

    if (isMachineIdExist(new_machine.id)) {
        printf("ID já existente.\n");
        return;
    }

    printf("Digite o nome da máquina: ");
    fgets(new_machine.name, sizeof(new_machine.name), stdin);
    new_machine.name[strcspn(new_machine.name, "\n")] = 0;

    printf("Digite a temperatura mínima: ");
    scanf("%f", &new_machine.temp_min);
    printf("Digite a temperatura máxima: ");
    scanf("%f", &new_machine.temp_max);

    printf("Digite a humidade mínima: ");
    scanf("%f", &new_machine.hum_min);
    printf("Digite a humidade máxima: ");
    scanf("%f", &new_machine.hum_max);

    printf("Digite o comprimento do buffer circular: ");
    scanf("%d", &new_machine.circular_buffer_length);
    printf("Digite o comprimento da janela da mediana móvel: ");
    scanf("%d", &new_machine.median_window_length);

    strncpy(new_machine.state, "ON", sizeof(new_machine.state) - 1);
    new_machine.current_temp = new_machine.temp_min;
    new_machine.current_hum = new_machine.hum_min;
    machines[machine_count] = new_machine;
    machine_count++;

    printf("Máquina adicionada com sucesso.\n");
}

// Função para remover uma máquina
void removeMachine() {
    if (machine_count == 0) {
        printf("Nenhuma máquina para remover.\n");
        return;
    }

    printf("Digite o ID da máquina que deseja remover: ");
    int machine_id;
    scanf("%d", &machine_id);

    int machine_index = findMachineById(machine_id);
    if (machine_index == -1) {
        printf("Máquina não encontrada.\n");
        return;
    }

    if (strcmp(machines[machine_index].state, "OP") == 0) {
        printf("Máquina em operação. Não pode ser removida.\n");
        return;
    }

    for (int i = machine_index; i < machine_count - 1; i++) {
        machines[i] = machines[i + 1];
    }
    machine_count--;
    printf("Máquina removida com sucesso.\n");
}

// Função para verificar o status das máquinas
void checkMachineStatus() {
    if (machine_count == 0) {
        printf("Nenhuma máquina disponível no momento.\n");
        return;
    }

    for (int i = 0; i < machine_count; i++) {
        printf("ID: %d, Nome: %s, Status: %s\n", machines[i].id, machines[i].name, machines[i].state);
    }
}



















// Main function
int main() {
    MachineConfig machines[MAX_MACHINES];
    int machine_count = 0;

    int option;
    do {
        printf("\nMenu:\n");
        printf("1. Load config from file (USAC12)\n");
        printf("2. Export operations to CSV (USAC13)\n");
        printf("0. Exit\n");
        printf("Enter your choice: ");
        scanf("%d", &option);

        switch (option) {
            case 1: { // Load config from file
                char config_file[100];
                printf("Enter the configuration file name: ");
                scanf("%s", config_file);

                if (load_machine_configs(config_file, machines, &machine_count)) {
                    display_machine_configs(machines, machine_count);
                } else {
                    fprintf(stderr, "Failed to load machine configurations.\n");
                }
                break;
            }

            case 2: { // Export operations to CSV
                Operation operations[] = {
                    {"OP", "Cutting", 15, "", 25.0, 60.0},
                    {"ON", "Drilling", 12, "", 23.5, 55.0},
                    {"OFF", "Polishing", 8, "", 26.0, 65.0},
                };

                // Generate timestamps for the operations
                for (int i = 0; i < sizeof(operations) / sizeof(operations[0]); i++) {
                    get_current_timestamp(operations[i].timestamp, sizeof(operations[i].timestamp));
                }

                const char *csv_file_name = "machine_operations.csv";
                create_operations_csv(csv_file_name, operations, sizeof(operations) / sizeof(operations[0]));
                break;
            }

            case 0: // Exit
                printf("Exiting program.\n");
                break;

            default:
                printf("Invalid option. Please try again.\n");
                break;
        }
    } while (option != 0);

    return EXIT_SUCCESS;
}
