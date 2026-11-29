// 5.
#include<stdio.h>
int main ()
{
int a=0, b=-1, c=0, d=-1, e;
e= a++&&--b|| c++ && --d;
printf ("%d %d %d %d %d\n" ,a, b, c, d, e);
e=a++&--b||c++&--d;
printf ("%d %d %d %d %d", a, b, c, d, e);
}
// A. 1 -1 1 -1 0 2 -2 2 -2 0
// B. 0 -1 0 -1 1 2 -2 2 -2 0
// C. 1 -1 1 -1 1 2 -2 2 -2 1
// D. 1 -1 1 -1 0 1 -1 1 -1 0
// Answer: A