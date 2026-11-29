// 2.
// What will be the output of the following C code?
#include<stdio.h>
int fun1(int x, int y)//5 3 //4 8 //3 12 //2 15//1 17//0 18
{
if (x == 0)
return y;//18
else
return fun1(x - 1, x + y); //5-1=[4]   5+3=[8] 
} 

int main()
{
int k = fun1(5,3);//18
printf("%d ",k);//18 ans
return 0;
}