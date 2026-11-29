#include<stdio.h>


// array of pointer
int main()
{

    int num1, num2,num3, num4;
    //Q. store an address of num1,num2,num3,num4 in to pointer var ?
   
    int * parr[4];//array of pointer
    parr[0]=&num1;//into 1st ele of array of pointer assigning an address of num1 
    parr[1]=&num2;//into 2nd ele of array of pointer assigning an address of num2
    parr[2]=&num3;//into 3rd ele of array of pointer assigning an address of num3
    parr[3]=&num4;//into 4th ele of array of pointer assigning an address of num4

    *parr[0]=10;
    printf("\n num1=%d",num1);//10
    *parr[1]=20;
    printf("\n num2=%d",num2);//20
    *parr[2]=30;
    printf("\n num3=%d",num3);//30
    *parr[3]=40;
    printf("\n num4=%d",num4);//40



    // int * ptr1=&num1;
    // int * ptr2=&num2;
    // int * ptr3=&num3;
    // int * ptr4=&num4;


}