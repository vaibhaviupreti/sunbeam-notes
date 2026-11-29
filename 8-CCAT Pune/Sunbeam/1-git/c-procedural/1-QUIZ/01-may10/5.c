// 5. What will be the output?
#include<stdio.h>
int main()
{
    float x = 'a'; //has 97 ascii (default 6 decimal places for float).
    char ch=128;
    printf("%f", x);
    printf("\t%d", ch);
    return 0;
}
// Answers
// 1. 97.000000 128
// 2. 97.00 0
// 3. 97.000000 -128
// 4. Compile Time Error

// signed char value overflow=> so, 128 - 256 = -128.