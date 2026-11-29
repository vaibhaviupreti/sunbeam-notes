#include<stdio.h>
#define PI 3.142 //symbolic constsnt
#define sum(a,b) (a+b)//macro
//Limitation of macro
//1. macro are not type safe
//2. macro are not used to avoid the time over heade

//Note:- Macro is used to reduce an efforts of dev/programmer/user
      //   10     20   
// int sum(int a, int b)
// {         //10+20 => 30  
    // sum(10,20);
//     return a+b;

// }

int main()
{

    double area;

    //area=PI*12*12;
    // =3.142*12*12
    //printf("\n area of circle=%.2lf",area);
    int res;
    res=sum(10,20);//calling macro
       //(a+b)=> (10+20)
    printf("\n Sum=%d",res);
    //30

    //Predefined Symbolic Constants
    printf("\n We are at line no=%d",__LINE__);//30
    printf("\n File name=%s",__FILE__);//demo2.c
    printf("\n Date=%s",__DATE__);//5/22/2025
    printf("\n Time=%s",__TIME__);//04:12:16
}