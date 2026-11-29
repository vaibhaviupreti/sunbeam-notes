// 1. What is the output of following program?
#include<stdio.h>
int main()
{
int a=10,i = 20;
char b;
printf("%d\n",(sizeof(i-a)+sizeof(b))); // int = 4byt + char 1byt = 5
return 0;
}

// Answers
// 1. 11
// 2. 10
// 3. 5-ans
// 4. 0