#include<stdio.h>


//dec , oct , hex Constants
int main()
{
    int num1=12;//dec
    int num2=015;//oct (Note:- if value is starting with 0(zero) then it octal constant value)
    int num3=0x12;//hex (Note:- if value is starting with 0x(zerox) then it is hex constant value)
    printf("\n oct of dec num1=%o",num1);//14 =>dec to octal
    printf("\n oct of hex num1=%x",num1);//c  => dec to hex
    printf("\n oct of oct num2=%o",num2);//15// printerd octal value using %o
    printf("\n dec of oct num2=%d",num2);//13 => oct to dec 
    printf("\n hex of oct num2=%x",num2);//d => oct to hex 

    printf("\n dec of hex num3=%d",num3);//18 hex to dec
    printf("\n oct of hex num3=%o",num3);//22 hext to oct
    printf("\n hex of hex num3=%x",num3);//12 hex
}