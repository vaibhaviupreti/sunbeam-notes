#include<stdio.h>

// nested if ... else... :-
    //when you write the if stmt inside another if stmt then it nested if stmt.
    // if you want to check the multiple condition then you can use 
//nested if stmt.
int main()
{

    int num1=10, num2=20 , num3=50;
    //Q. Find out the largest number outof num1 , num2  and num3?

    if(num1>num2)//10>20 => 0
    {
        //nested if
       if(num1>num3)//40> 50 => 0 
       {
            printf("\n num1 is the largest number...");
       }
       else
       {
            printf("\n num3 is the largest number...");
       }
        
    }
    else
    {
        if(num2>num3) //20> 50 => 0
        {
             printf("\n num2 is the largest number...");
        }
        else
        {
            printf("\n num3 is the largest number...");
        }

    }
}