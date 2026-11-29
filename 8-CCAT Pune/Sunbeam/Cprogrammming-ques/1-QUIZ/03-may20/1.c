// 1. What is the output of the following code?
#include<stdio.h>
void main()
{
int s=0;
while(s++<10) //used 0 val 1-true ....used 3 val 4..used 9,val 10
{
if(s<4 && s<9) //4<4 false
continue;      //skipped
printf("\n%d\t",s); //4 5 6 7 8 9 10
}
}
// Answers
// 1. 1 2 3 1 0
// 2. 4 5 6 7 8 9
// 3. 4 5 6 7 8 9 10 - answer
// 4. 1 2 3 4 5 6 7 8 9