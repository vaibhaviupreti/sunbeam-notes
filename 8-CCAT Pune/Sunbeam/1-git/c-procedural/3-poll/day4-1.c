#include<stdio.h>
int main()
{
    // 4 2 1
    int a=2,b=3;// a=10  b=11 
    int result=printf("XOR=%d\n", a^b); //01//prints XOR=1\n//returns 7
    int result1=printf("AND=%d\n",a&b); //10//prints AND=2\n//returns 7
    printf("%d\n",result);
    printf("%d\n",result1);
    return 0;
}