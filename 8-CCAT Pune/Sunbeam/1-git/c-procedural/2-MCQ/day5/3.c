// 3)
#include<stdio.h>
int main ()
{
int b=15, c=5, d=8, e=8, a;
a = b> c? c>d? 12: d>e? 13: 14: 15; 
printf ("%d", a);
return 0;
}
// A) 13
// B) 14-ans
// C) 15
// D) 12
// Answer: B

// logic:
//b>c 15>5 yes
//c>d 5>8:false
//d>e 8>8:false
// gives 14 finally