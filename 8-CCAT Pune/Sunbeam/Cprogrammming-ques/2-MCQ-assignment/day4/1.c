// 1.
#include<stdio.h>
void main ()
{
int i = 10;
i = !i > !14; //precedence" [! > =] //!10 > !14 => 0
printf ("%d", i); //0
}
// A. 10
// B. 14
// C. 0
// D. 1
// E. None of these

// precedence shortcut: PUMA REBook LT AC