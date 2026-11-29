#include<stdio.h>
#include<stdlib.h>

typedef struct demo1
{
    int num;
    char ch;
}demo;

int main()
{
    demo d1;
    d1.num = 10;
    d1.ch = 'a';
    printf("%d %c \n",d1.num,d1.ch);//10 a

    demo *ptr;
    ptr=&d1;
    printf("%d %c \n",ptr->num , ptr->ch);//10 a


    return 0;
}
