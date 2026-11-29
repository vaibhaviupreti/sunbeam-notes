#include<stdio.h>

//ternary op (?:)=> used to check the condition
int main()
{

    // syntax
    //operand1 ? operand2 : operand3
    //condition ? true part : false part;
    int num1=10,num2=20;

    //Q. Find the largest number outof num1 and num2?
    
     //operand1 ?   operand2                            :  operand3
    //condition ?   true part                           : false part;
    num1>num2? printf("num1 is the largest number...!") : printf("num2 is the largest number...!");
 // 10  > 20 => false => 0

    -10?printf("\nHello") : printf("\nHi");//Hello
    //non zero=> true
    //only 0=> false
}