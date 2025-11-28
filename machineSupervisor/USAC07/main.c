#include <stdio.h>
#include "file.h"

int main(void) {

    int buffer[10] = {4,5,7,1,2,4,6,5,5,3};
    int length = 10;
    int tail = 5;
    int head = 4;

    int res = get_n_element(buffer, length, &tail, &head);

    printf("\n O número de elementos no buffer é %d.\n", res);

    return 0;
}