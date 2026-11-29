// 3.
// What will be the output of the following C code?
#include<stdio.h>

int f1(int c) //5 //4 //X
{
if(c==0)
return 0;
else
{
printf("i"); //i i i i //X
f1(c--); //4 //3 //2 //1 //0 // wrong X
//important*___ f1(c--); this will pass original c, instead of decremented value, everytime...**
}
} 

int main()
{
int a;
a=f1(5); //0 wrong
printf("%d",a);
return 0;
}

//iiii0
//YOUR output interpretation is wrong here
// it will be infinite recursion: STACK OVERFLOW
// Post-decrement: c-- → use c, then decrement.
// Recursion Trap: f1(c--) passes original c, not c-1.