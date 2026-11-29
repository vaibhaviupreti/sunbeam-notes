// What is the range of values for a signed short data type in C?
// A) -128 to 127
// B) -32,768 to 32,767
// C) -2^31 to 2^31 - 1
// D) 0 to 65,535

#include <stdio.h>
#include <limits.h>

int main() 
{
    printf("size of signed short int %d to %d",SHRT_MIN,SHRT_MAX);
    return 0;
}
