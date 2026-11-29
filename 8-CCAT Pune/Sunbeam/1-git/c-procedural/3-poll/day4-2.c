#include<stdio.h>
int main()
{
    int a,b,c;
    a=8,b=2;
    c=a<<b && a>>b;
    // a<<b: 8<<2
    // a>>b: 8>>2
    printf("%d ,%d ,%d",a,b,c);//8 2 
    return 0;
}

// a << b  =  a × (2^b)
// a >> b  =  a ÷ (2^b)