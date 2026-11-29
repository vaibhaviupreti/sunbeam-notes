// 1)
#include<stdio.h>
int main ()
{
int i = 5;
while (i--, --i >= 1) //4,3(T)//2,1
{
printf ("%4d", i); //____3//___1    
}
return 0;
}
// A) 5 3
// B) 3 5
// C) 3 1 //amns
// D) 3 3
// Answer: C

//concept: 
// Comma Operator: Evaluates expressions left to right, returns the last one