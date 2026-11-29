#include<stdio.h>
//scanf()
int main()
{

    int num1;
    char ch;
    double dvar;
    //Q. Input the value of 3 variable from terminal using single scanf()?
    printf("\n enter the value for ch, num1, dvar=");
    //static inline int scanf(const char *__format, ...)
    int c= scanf("%c%d%lf",&ch,&num1,&dvar);
    //Note:- scanf() it returns count of how many values it has inputed

    printf("\n ch=%c \n num1=%d \n dvar=%.2lf",ch,num1,dvar);
    printf("\n c=%d",c);//3

    c= scanf("%c%d",&ch,&num1);// this scanf() inputing value for 2 variables so return 2

    printf("\n c=%d",c);//2
}