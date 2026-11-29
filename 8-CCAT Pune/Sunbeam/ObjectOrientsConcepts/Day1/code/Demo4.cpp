#include<stdio.h>
//reference variable:- It is a nick name or some ather name given to the variable
int main()
{
    int num1=10;
    //give a nick name/ some name to variable num1
    int & refNum1=num1;// here refNum1 is reference variable of num1
    //refNum1 is some other name given to num1 variable 

    // int & refNum1;//not ok as you cant keep reference var uninitialized

    //int & refNum1=NULL; //not ok as  you cant initialized reference var with NULL value


    printf("\n value in refNum1 => %d",refNum1);//10

    refNum1=20;// here mmodifying the value using reference variable
    printf("\n num1=%d",num1);//20

    int num2=30;
    refNum1=num2;//ok// here value within num var which is 30 will be assigned in memory of refNum1(num1)
    printf("\n refNum1=%d",refNum1);// ?
}