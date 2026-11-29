#include<stdio.h>

//const
int main()
{

    // Q. Find out the Area of a  circle ?
    //PI r res to the pow 2
    const double PI=3.142;//PI is read only and it's
    //value can not be  modified after it's initlialization
    //PI=345345.234;//not ok as PI is constant(read only)

    const int temp;
    //temp=10;//Not ok//assignmet not ok as temp is const
    printf("\n area of Circle=%.2lf",PI*15*15);
    // Q. Modify the value of const PI indirectly ?
    double * dptr=&PI; //dptr is pointer to double and it is holdiong
    //an add of PI
    *dptr=32423.234; //we modifying the value of const PI indirectly
                //using pointer
    printf("\n PI=%.2lf",PI);// 32423.234





}