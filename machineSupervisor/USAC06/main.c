#include <stdio.h>

extern int dequeue_value(int* buffer, int length, int* tail, int* head, int* value);

int main() {
    // Initialize buffer, tail, and head pointers
    int buffer[5] = {10, 20, 30, 40, 50}; // Example buffer with 5 elements
    int length = 5;                      // Length of the buffer
    int tail = 0;                         // Initialize tail to 0 (start of buffer)
    int head = 0;                         // Initialize head to 0 (start of buffer)
    int value;                            // Variable to store the dequeued value

    // Output the current state
    printf("Buffer before dequeue:\n");
    for (int i = 0; i < length; i++) {
        printf("buffer[%d] = %d\n", i, buffer[i]);
    }

    printf("tail = %d, head = %d\n", tail, head);

    // Dequeue the oldest value
    int result = dequeue_value(buffer, length, &tail, &head, &value);

    // Output the result and the dequeued value
    if (result == 1) {
        printf("\nDequeued value: %d\n", value);
    } else {
        printf("\nBuffer is full. Cannot dequeue.\n");
    }

    // Output the state after dequeue
    printf("\nBuffer after dequeue:\n");
    for (int i = 0; i < length; i++) {
        printf("buffer[%d] = %d\n", i, buffer[i]);
    }

    printf("tail = %d, head = %d\n", tail, head);

    return 0;
}
