// 3.
#include <stdio.h>
int main ()
{
int a, b;
a = 4, b = 0;
int result = printf ("%d ", (a--) + sizeof(++b));//prints 8,stores 2
printf ("%d %d %d", a, b, result); //prints: 3 0 2
return 0;
}

// A.8 3 0 2 -ans
// B.8 4 1 2
// C.4 4 0 8
// D.8 3 0 1