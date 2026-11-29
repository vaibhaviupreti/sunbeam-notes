#include<stdio.h>
//recursion 
//recursive function without termination condition leads in to stack overflow
//which further results into abnormal termination of your program
int hi()
{
    //body function
    printf("\n Hello Students...!");
    hi(); //recursive function call
}

int num1;
int hi1()
{

    if(num1> 5) //termination condition
        return 0 ;
    else
    {
        printf("\n %d",num1);
         num1++;
    }
    hi1(); //recursive function call
}


int main()
{
    // hi();
    hi1();
}