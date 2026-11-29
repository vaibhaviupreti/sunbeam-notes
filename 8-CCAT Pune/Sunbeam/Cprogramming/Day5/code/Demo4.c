#include<stdio.h>

int main()
{

    // & => bitwise AND
    // &&=> logical

    // LHS && RHS => if LHS is false then RHS will not be executed
    int num1=0 , num2=0; 
            // 0 && 
     int res= num1++ && num2++;//in this case LHS of && is false 0 hence 
    // //RHS will never be executed,RHS=> num2++ will never be executed 
    // printf("\n num1=%d",num1);//1
    // printf("\n num2=%d",num2);//0
    // printf("\n res=%d",res); //0 

    // | => bitwise OR 
    // ||=> logical OR

    num1=0;
    num2=0;
       // 1    || 
    res=++num1 || ++num2;// //in this case LHS of || is true 1 hence 
    //RHS will never be executed,RHS=> ++num2 will never be executed 
    printf("\n num1=%d",num1);//1
    printf("\n num2=%d",num2);//0
    printf("\n res=%d",res); //1
 


}


