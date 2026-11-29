#include <stdio.h>

void accept(int x,int y)  //applicable in call by value
// void accept(int * x,int * y) //applicable in call by address/ reference
{
    printf("enter num 1 : "); 
    scanf("%d",&x);
    printf("enter num 2 : ");
    scanf("%d",&y);
}

void display(int a, int b){
    printf("value of num 1 is %d\nvalue of num 2 is %d",a,b);
}

 int num1=200,num2=300;

int main(){
    int num1=10, num2=20;
    printf("Hello !\n");

    accept(num1,num2); //call by value - takes local variable from the scope
    // accept(&num1,&num2); //call by address or reference - prefer this if you want to get updated user values
    display(num1,num2);  //call by value
}