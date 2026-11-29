#include<stdio.h>

//scanf():- Predefined function used to read the value from input device
int main()
{

    int num1;
    printf("\n address of num1=%u",&num1);//addresses are unsigned int

    num1=123;
    printf("\n Entewr the value of num1=");
    //to input value of num1 from terminal(user)
    //static inline int scanf(const char *__format, ...)
    // scanf("%d",address_of_variable);

    scanf("%d",&num1);//10//scanning the value of num1 from terninal(end user)

    printf("\n num1=%d",num1);//10

    
    char ch;
    printf("\n Enter the value for ch=");
    // getchar();//statndard function used to read 1 char at a time from terminal
    // scanf("%c",&ch);
    // or
    scanf("%*c%c",&ch);
    printf("ch=%c",ch);//ASCII value

    double dvar;
    printf("\n Enter the cvalue for dvar");
    scanf("%lf",&dvar);//123.23
    printf("\n dvar=%.2lf",dvar);//123.23
}