#include <stdio.h>
#include "file.h"

int main(void) {
    int buffer[] = {1,2,3,4,0};
    int length = 5;
    int tail = 0;
    int head = 4;
    int value = 100;

	printf("\nO buffer original é: %d", buffer[0]);

	for (int i = 1; i < length; i++) {

		printf(", %d", buffer[i]);

    }

    int res =  enqueue_value(buffer, length, &tail, &head, value) ;

    printf("\n%d", res);
    printf("\nO buffer alterado é: %d", buffer[0]);

	for (int i = 1; i < length; i++) {

			printf(", %d", buffer[i]);

    }

    return 0;
}