#include<stdio.h>
//bool and wchar_t data types in C_Programming Language
int main()
{
    // int flag=1;//true
    //          //0  //false 
    bool flag=false;//true/ false

    if(flag)//false 
    {
        printf("\n flag value=%d",flag);//1
    }
    else
    {
        printf("\n flag value=%d",flag);//0
    }

    printf("\n sizeof bool flag=%d",sizeof(flag));//1 byte

    // char ch;
    wchar_t ch='@';

    printf("\n ch=%d",ch);
    printf("\n sizeof wchar_t ch=%d",sizeof(ch));//2 or 4 byte
}