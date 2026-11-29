#include<stdio.h>

//logical NOT !
int main()
{

    int num1=10;
    int res= !(-10);//logical NOT !
          // !1 =>  0
    printf("\n int res=!10 =%d",res);//0

    res= !((20!=0) && (-10<0));
       //     1    &&  1  =>1
       //!(1)=> 0
    printf("\n res= !((20!=0) && (-10<0)) =%d",res);
        /*
    
        Paper work 
     truth table for logical NOT !
      I/P   O/P
      0     1
      1     0

    */
}