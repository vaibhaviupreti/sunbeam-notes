#include<stdio.h>
//Manipulating value of variable using pointer
//Pointer:-use to store an address of other variable
int main()
{
    int num1=10;
    int * ptr;
    ptr=&num1;
    *ptr=50;
    printf("\n num1=%d",num1);//10 or 50

}