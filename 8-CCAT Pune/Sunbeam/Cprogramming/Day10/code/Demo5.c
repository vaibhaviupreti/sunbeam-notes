#include<stdio.h>

//const with pointer
int main()
{

    int num1=10,num2=20;
    int * const ptr=&num1;

     printf("\n *ptr=%d",*ptr);//10

     //ptr=&num2; // not ok as int * const ptr

     printf("\n *ptr=%d",*ptr);//20
}