#include<stdio.h>


//call by address
void accept(int * num1 , int *  num2)//num1 and num2 are pointer here=> pass by address or or call by reference
{
    printf("\n Enter the value of num1=");
    scanf("%d",num1);//11
    printf("\n Enter the value of num2=");
    scanf("%d",num2);//22
}
void display(int num1 , int num2) //pass by value
{
    printf("\n num1=%d",num1);   //11
    printf("\n num2=%d",num2);   //22

}
int main()
{

    int num1=10 ,num2=20;//local variable
    accept(&num1,&num2);//call by address or call by reference
    display(num1,num2);//call by value
    //Q. write 2 function called accept which will accept the value
    //of num1 and num2  and function called display to print the value of
    //num1 and num2 ?
}