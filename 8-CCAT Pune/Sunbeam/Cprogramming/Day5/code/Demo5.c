#include<stdio.h>

// if ... else...
int main()
{

    int num1=10, num2=20;
    //Q. Find out the largest number outof num1 nad num2?

    // compare the num1 and  num2 for greater than 
   // 10 > 20 => false =>0 
    // num1>num2; //relational op
    //     if above condition fails => pritnt => num2 is largest
    //     otherwise print num1 is the largest number
      //10 > 20=> 0
    if(num1>num2)
    {
        //true part
        printf("\n num1 is the largest number...!");
    }
    else
    {
        //false part
      printf("\n num2 is the largest number...!");

    }
    //Note:- Either true part will be execute or false part will be executed 
    //as per the output of condition at a time both the parts will not be executed


}

