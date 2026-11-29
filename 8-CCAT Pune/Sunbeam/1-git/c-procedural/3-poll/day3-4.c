#include<stdio.h>
int main()
{
    signed char ch; //-128 to 127
    ch = 128; //128-256=-128(signed overflow x-125)
    printf("%d\n", ch);
    return 0;
}

// You're assigning 128, which is out of range
// C handles it via wrap-around (2’s complement)

// underflow
// signed: 256-|x|
// unsigned: 256-|x|

// overflow
// signed: x-256
// unsigned: x%256
