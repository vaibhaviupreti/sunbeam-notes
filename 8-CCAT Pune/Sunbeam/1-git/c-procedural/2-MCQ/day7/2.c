// 2)
#include<stdio.h>
int main () {
int i = 10;
for ( ; ; )
{
int temp = i--; //10//9//8//7
int result = temp * i; //10*9=90//72//56//42//break the loop
printf ("%4d", result); 
if (result < 50) //42<50->break the loop
break;
}
return 0;
}
// A) 100 81 64 49
// B) 90 72 56 42
// C) Infinite Loop
// D) Syntax Error
// Answer: B