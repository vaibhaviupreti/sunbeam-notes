#include<stdio.h>

//type of error
int main()
{

    //compile time error 
    // printf("\n Hello Sunbeam...!")
    printf("\n Hello Students...!");

    
    int num1=10;
    //runtime error => no compile time, error arises at runtime
    int res=num1/0; //infinity=> lead to abnormal termination of my program at runtime
    printf("\n res=%d",res);


}