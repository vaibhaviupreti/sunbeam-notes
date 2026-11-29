// 5.
// What will be the output of the following code?
#include <stdio.h>
int main () {
short x = 32767; //by default signed short:-32767 to 32767
x = x + 1; //32768-out of range
printf ("%d\n", x); //32768 - 2^16 = 32768 - 65536 = -32768.
return 0;
}

// A) 32768
// B) -32768
// C) 0
// D) 32767