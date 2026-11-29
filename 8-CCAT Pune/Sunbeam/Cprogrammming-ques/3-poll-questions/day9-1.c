#include <stdio.h>//
int x=12; //12

void fun();

int main()
{
int x=10;//10
fun(x);
return 0;
}

void fun()
{
printf("%2d",x-=2); //12-2=10,8,6,4,2,0 ans
if(x)
fun();
return ;
}