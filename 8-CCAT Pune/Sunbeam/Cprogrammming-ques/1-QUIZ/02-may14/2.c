// 2. What will be the output of following program ?
#include<stdio.h>
enum menu{ a=2,b,c,d=-1,e};
enum menu m;
int main()
{
printf("%d %d",b+a,e+d);
printf("\n%d",m);
}
// Answers
// 1. 2 3
// 2. 0 1
// 3. 5 -1-answer
// 4. Error

// a  b   c   d   e
// 2  3   4   -1  0

//b+a,e+d=> 3+2,0+(-1) => 5,-1