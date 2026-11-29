#include <stdio.h>
#include <math.h>

int main() {
    int num, temp, count = 0;

    printf("Enter a number: ");
    scanf("%d", &num);

    temp = num;

    // Step 1: Count number of digits
    while (temp > 0) {
        count++;
        temp /= 10;
    }

    temp = num;

    printf("Digit\tPlace Value\n");

    // Step 2: For each digit, calculate its place value
    while (count > 0) {
        int divisor = (int)pow(10, count - 1); // 1000, 100, 10, 1 etc.
        int digit = temp / divisor;
        int placeValue = digit * divisor;

        printf("%d\t%d\n", digit, placeValue);

        temp %= divisor; // remove the leftmost digit
        count--;
    }

    return 0;
}
