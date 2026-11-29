#include<stdio.h>

//type modifier
int main()
{

     int rollNo1;//4 byte => 2 byte needs => 4-2=> 2 byte wasted

    short int rollNo2;//2 byte
    // or 
    short rollNo3; //ok

    printf("\n sizeof int rollNo1=%d",sizeof(rollNo1));//4
    printf("\n sizeof short int rollNo2=%d",sizeof(rollNo2));//2
    printf("\n sizeof short int rollNo3=%d",sizeof(rollNo3));//2

    long int num1;

    printf("\n sizeof  long int num1=%d ",sizeof(num1));//4

    long long num2;
    printf("\n sizeof  long int num2=%d ",sizeof(num2));//8

    long double dvar;
    printf("\n sizeof   long double dvar=%d ",sizeof(dvar));//16

    // long float fvar;//not ok

}