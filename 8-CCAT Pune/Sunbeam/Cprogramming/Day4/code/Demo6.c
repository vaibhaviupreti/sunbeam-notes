#include<stdio.h>

int main()
{

    int num1=10;

    num1+=4;//shorthand increment
    /*

        num1+=4;
        num1=num1+4;
        num1=10+4;
        num1=14
    
    */
    printf("\n num1=%d",num1);//14

   

    num1-=3;
     /*
        num1-=3;
        num1=num1-3;
        num1=14-3;
        num1=11;
    
    */
    printf("\n num1=%d",num1);//11
}