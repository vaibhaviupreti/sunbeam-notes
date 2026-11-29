#include<stdio.h>
int main(void)
{
extern int num;
static int i = 1;
for( static int i =1 ; i < num ; i++) // ❌ illegal in C(not in c++)
// for(  ; i < num ; i++) // correct form to use
printf("%d ",num++);
return 0;
} 
int num = 3;