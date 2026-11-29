#include<stdio.h>
//scanf()
int main()
{

    int num1;
    char ch;
    double dvar;
    //Q. Input the value of 3 variable from terminal using single scanf()?
    printf("\n enter the value for ch, num1, dvar=");
     scanf("%c%d%lf",&ch,&num1,&dvar);

    printf("\n ch=%c \n num1=%d \n dvar=%.2lf",ch,num1,dvar);

}