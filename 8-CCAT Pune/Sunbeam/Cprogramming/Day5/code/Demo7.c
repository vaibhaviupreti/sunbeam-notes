#include<stdio.h>

//if ... else if.... else :-// if you want to check the multiple condition then you can use 

int main()
{
    
    int num1=60, num2=70 , num3=100;
    //Q. Find out the largest number outof num1 , num2  and num3?
    //(dont use nested if)
    // LHS     &&  RHS    
     //60>70 =>0
   if(num1>num2 && num1>num3)
   {
        //true part
        printf("\n num1 is the largest number...!");
   }
   else if(num2>num3)//70>100=> 0
   {
        printf("\n num2 is the largest number...!");
   }
   else
   {
        printf("\n num3 is the largest number...!");
   }


}