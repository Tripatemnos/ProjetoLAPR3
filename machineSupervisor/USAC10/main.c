#include <stdio.h>
#include "asm.h"

int main() {
    int vec[] = {1,5,3,4,2};
    int length = sizeof(vec) / sizeof(vec[0]);
    int result;

    // Test sorting in ascending order
    if (sort_array(vec, length, 1)) {
        printf("Sorted (ascending): ");
        for (int i = 0; i < length; i++) {
            printf("%d ", vec[i]);
        }
        printf("\n");
    } else {
        printf("Sorting failed.\n");
    }

    // Test median
    if (median(vec, length, &result)) {
        printf("Median: %d\n", result);
    } else {
        printf("Median calculation failed.\n");
    }

    return 0;
}
