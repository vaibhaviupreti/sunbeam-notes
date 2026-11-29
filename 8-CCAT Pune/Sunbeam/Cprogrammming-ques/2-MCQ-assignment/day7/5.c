// 5)
#include<stdio.h>
enum {num1=5,num2};//num2 automatically incremented
int main ()
{
while(num1--) //modification not allowed
{
if (--num1)
{
printf ("%4d", num1++);
}
}
return 0;
}
// What will be the output of the above code?
// A) Compile Time Error. num1 cannot be decremented.
// B) The code will execute in infinite mode.
// C) The code will execute successfully and print 4 to 1.
// D) The code will execute successfully and print 3 to 1.
// Answer: A


// some important points:
// We can't change enum values because they are constants, not variables — defined at compile time.
// This ensures predictable, fixed values for better code reliability and prevents accidental modification.

// You cannot print the address of an enum value (like &num1) because enums are not variables, they are named constants (like #define).

//automatic ordering :useful when natural ordering (like days or levels) is desired.