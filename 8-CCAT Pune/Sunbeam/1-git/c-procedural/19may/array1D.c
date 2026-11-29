// array of pointers
#include <stdio.h>

int main(){
    int num1,num2,num3;
    int * parr[] = {&num1,&num2,&num3};
    // setting value of integer variables using array of pointers:
    * parr[0]=10;
    * parr[1]=20;
    * parr[2]=30;
    // printing those values on terminal:
    printf("num1: %d\nnum2: %d\nnum3: %d",num1,num2,num3);
    // checking array address: it takes 8bytes in 64 bit processor:
    printf("\nlocation 0 address: %u",&parr[0]); //100
    printf("\nlocation 1 address: %u",&parr[1]); //108
    printf("\nlocation 2 address: %u",&parr[2]); //116
}