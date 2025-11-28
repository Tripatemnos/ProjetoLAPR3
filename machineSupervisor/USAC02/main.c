#include <stdio.h>
#include "asm.h"

int main(void) {
    int n = 11;
    char bits[5] = {0};

    int result = get_number_binary(n, bits);

    if (result) {
        printf("Binary representation of %d is: ", n);
        for (int i = 0; i < 5; i++) {
            printf("%d", bits[i]);
        }
        printf("\n");
    } else {
        printf("Error: Number out of range or negative.\n");
    }

    return 0;
}
