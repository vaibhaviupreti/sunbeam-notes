#include<stdio.h>
// #define PI 3.142

int main()
{
    
    #if defined PI

        printf("Defined");
    #else
        printf("\n Non defined");
    #endif

}