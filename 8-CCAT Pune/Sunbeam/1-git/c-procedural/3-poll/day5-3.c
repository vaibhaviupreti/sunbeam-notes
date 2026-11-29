#include <stdio.h>
int main()
{
    int DacCapacity = 120;
    if (DacCapacity = 240);        // <== problem 1: assignment instead of comparison, and semicolon ends the if
        printd("Sunbeam Pune");    // <== problem 2: 'printd' is a typo (should be 'printf')
    else if (DacCapacity == 120)   // <== problem 3: else-if without matching if body
        printf("Sunbeam Karad");
    else
        printf("Sunbeam Market Yard");
    return 0;
}
