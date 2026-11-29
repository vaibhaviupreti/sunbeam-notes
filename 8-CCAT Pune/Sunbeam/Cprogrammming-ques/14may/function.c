#include <stdio.h>

  // function declaration
    int sum(int num1,int num2);
    
    // function definition
    int sum(int num1,int num2)
    {
        return num1+num2;
    }

int main(){
    //variable declaration
    // int num1,num2;

    // function call
    int result = sum(2,4); //6
    int result2 = sum('2',4); //54
    printf("\nsum : %d",result);
    printf("\nsum : %d\n",result2);
}