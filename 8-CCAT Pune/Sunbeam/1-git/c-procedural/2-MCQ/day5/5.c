// 5)
#include<stdio.h>
int main ()
{
int num1 = 67, num2 = 99;
if (num1 == 'A') //no
printf ("A \n");
else if (num1 == 'C' && num2 == 'c')
printf ("C and c \n");
else if (num2 >= 90 || num1 >= 65)//yes
printf ("99 and 67 \n");
else
printf ("Invalid Comparison! \n");
return 0;
}
// A)Error: type Mismatch
// B) Prints A
// C) Prints C and c -Answer
// D) Prints 99 and 67 ans
// E) Invalid Comparison