#include<stdio.h>

//const with pointer
int main()
{

    // Q. Don’t allow to modify the  value of const PI indirectly using pointer
    //PI r res to the pow 2
    const double PI=3.142;//PI is read only and it's
   
    double const * dptr=&PI;

    // or
     
    // const  double  * dptr=&PI;
    
   // *dptr=24234.223;//Not ok as double const * dptr

    printf("\n area of Circle=%.2lf",PI*15*15);
   


}