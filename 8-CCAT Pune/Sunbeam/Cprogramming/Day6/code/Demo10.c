#include<stdio.h>
//break :- 
int num2=100;
void hi()
{
    printf("\n num2=%d",num2);//102
}
int main()
{

     int i;
    for(i=0;i<10;i++)
    {
        printf("\n Sunbeam Pune");
        printf("\n Sunbeam Karad");
        break;//jump stmt, it will terminate the current loop 
        printf("\n Sunbeam Kolhapur");
        printf("\n Sunbeam Satara");

    }
num2=102;
hi();
}

