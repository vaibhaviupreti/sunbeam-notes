#include<stdio.h>
int main()
{
    signed char a=-3;//-3
    unsigned char b;//b = 256 - 3 = 253
    printf("\n sunbeam%d\r-%d \n",a==b,b=a);
    // sunbeam0\r-%d 
    // (cursor here with:-%d)sunbeam0 
    // -253eam0 
    return 0;
}

// \r → carriage return (go to line start)