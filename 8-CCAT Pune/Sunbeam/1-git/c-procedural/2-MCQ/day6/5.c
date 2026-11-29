// 5. What will the output of the following code?
#include<stdio.h>
typedef enum {APTI, C=11, DS, CPP} MODULE;
int main ()
{
typedef MODULE SUBJECT;
SUBJECT s1;
s1 = APTI;
printf("%d",~!!s1); //~(!(!0))= =>~(!(1))=> -1
return 0;
}
// A) -1
// B) 0
// C) -2
// D) 1
// Answer: A