#include <stdio.h>
#include "func.h"

int main() {
    int value;

    // Test 1: Normal number with spaces
    char str[] = " 89 ";
    int res = get_number(str, &value);
    printf("%d: %d\n", res, value); // Expected output: 1: 89

    // Test 2: Invalid characters
    char str2[] = "8--9";
    res = get_number(str2, &value);
    printf("%d: %d\n", res, value); // Expected output: 0: 0

    // Test 3: Empty string
    char str3[] = "";
    res = get_number(str3, &value);
    printf("%d: %d\n", res, value); // Expected output: 0: 0

    // Test 4: Only spaces
    char str4[] = "    ";
    res = get_number(str4, &value);
    printf("%d: %d\n", res, value); // Expected output: 0: 0

    // Test 5: Negative number
    char str5[] = "-123";
    res = get_number(str5, &value);
    printf("%d: %d\n", res, value); // Expected output: 1: -123

    // Test 6: Positive number with leading sign
    char str6[] = "+456";
    res = get_number(str6, &value);
    printf("%d: %d\n", res, value); // Expected output: 1: 456

    return 0;
}
