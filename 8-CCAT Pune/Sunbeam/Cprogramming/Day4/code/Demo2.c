#include<stdio.h>

//unary op
int main()
{

    // int res=10+2*5;
    // int res=10*5/2;
    int num1=10;
    printf("\n num1=%d",num1);//10
    int res=num1++;//post increment op
    /*
        post increment op
        int res=num1++;
        step1: perform other operation 1st(assignment here)
                res=10;
        step2: after performing other operation(assignment here) 
        now increment the value of num1(operand)
            num1=num1+1
            num1=10+1
            num1=11
    */
    printf("\n num1=%d",num1);//11
    printf("\n res=%d",res);//10

    // post decrement
    num1=10;
    res=num1--;//post decrement
    num1+1;//num1+1=>10+1 =11
    num1++;//num1=num1+1=>10+1=11
    /*
        post decrement
         num1=10;
         res=num1--;

         step1: perform other operation 1st(assignment here)
                res=10;
        step2: after performing other operation(assignment here) 
        now decrement the value of num1(operand)
            num1=num-11
            num1=10-1
            num1=9
    */
    printf("\n num1=%d",num1);//9
    printf("\n res=%d",res);//10

}