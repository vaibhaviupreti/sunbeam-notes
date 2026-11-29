#include<stdio.h>

//unary
int main()
{

    int num1=10;

    //pre-increment op
    printf("\n num1=%d",num1);//10
    int res=++num1; //pre-increment op
    /*

        pre-increment op
        int res=++num1; pre-increment op
        step1:  we need to increment the operand(num1 here) 1st
            num1=num1+1
            num1=10+1
            num1=11
        step2: after incrementing the operand now perform other operation
        here assign the value into res
            res=num1
            res=11;


    */


    printf("\n num1=%d",num1);//11
    printf("\n res=%d",res);//11

    //predecrement op

    num1=10;
    res=--num1; //predecrement op
    // num1-1; //10-1=9
    // --num1;num1=num1-1= 10-1=>num1=9

    /*

        //predecrement op
         num1=10;
        res=--num1;

        step1:  we need to decrement the operand(num1 here) 1st
            num1=num1-1
            num1=10-1
            num1=9
        step2: after decrementing the operand now perform other operation
        here assign the value into res
            res=num1
            res=9;
    
        */

        printf("\n num1=%d",num1);//9
        printf("\n res=%d",res);//9
    
}