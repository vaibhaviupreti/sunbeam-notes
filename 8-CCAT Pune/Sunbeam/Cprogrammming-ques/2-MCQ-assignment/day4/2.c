// 2.
#include<stdio.h>
int main ()
{
unsigned int a = 65535; //in range
signed int b = -2; //in range
int c= (a > b) + 65535; //c= 65536
printf ("%d", c); //prints 65536
return 0;
}
// A.65534
// B.65535
// C.65536-ans
// D.65533

// concept:
// precedence+range of int(signed unsigned)

// Ranges
// Signed int (32 bits): -2^31 to 2^31-1 → -2,147,483,648 to 2,147,483,647.
// Unsigned int (32 bits): 0 to 2^32-1 → 0 to 4,294,967,295.

// to read how to handle overflow - signed / unsigned ? 
