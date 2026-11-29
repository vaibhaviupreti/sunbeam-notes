#include<stdio.h>

//call by value
void accept(int num1 , int  num2)
{
    printf("\n Enter the value of num1=");
    scanf("%d",&num1);
    printf("\n Enter the value of num2=");
    scanf("%d",&num2);
}
void display(int num1 , int num2)
{
    printf("\n num1=%d",num1);   //10
    printf("\n num2=%d",num2);   //20

}
int main()
{

    int num1=10 ,num2=20;//local variable
    accept(num1,num2);//call by value
    display(num1,num2);//call by value
    //Q. write 2 function called accept which will accept the value
    //of num1 and num2  and function called display to print the value of
    //num1 and num2 ?
}