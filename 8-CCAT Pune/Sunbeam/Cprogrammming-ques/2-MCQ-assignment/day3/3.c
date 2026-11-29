// 3.
#include<stdio.h>

void myFunc(){
    printf("\nhello");
    printf("\n(signed char)150: %d\n", (signed char)150); // -106
    printf("\n(unsigned char)-5: %d\n", (unsigned char)-5); // 251
    printf("\n(signed char)200: %d\n", (signed char)200); // -56
    printf("\n(unsigned char)260: %d\n", (unsigned char)260); // 4
    printf("\n(signed char)65: %c\n", (signed char)65); // A
    printf("\n(signed char)-130: %d\n", (signed char)-130); // 126
    printf("\n(unsigned char)-10: %d\n", (unsigned char)-10); // 246
    printf("\n(unsigned char)300: %d\n", (unsigned char)300); // 44
    printf("\n(unsigned char)66: %c\n", (unsigned char)66); // B
    printf("\n(signed char)100, (unsigned char)100: %d %d\n", (signed char)100, (unsigned char)100); // 100 100
}

int main ()
{
signed char a=322; //322-256=> 66
unsigned char b = -1; //255
printf ("%d %d %c", b-a, sizeof(a=1), a); 
                //255-66=189    1     B

// other examples related to this concept
myFunc();
return 0;
}

// A) 127, 4, -124
// B) -323,1, 322
// C) 127, 4, A
// D) 189,1, B -Ans

// concepts:
// Signed vs. Unsigned 
// Signed char: -128 to 127 (1 byte, 8 bits, includes negative).
// Unsigned char: 0 to 255 (1 byte, no negative).

//signed- overflow >127
// [no - 256]
//signed- underflow < -128
// [256- |no|]

//unsigned- overflow >256
// [no%256]
//unsigned- underflow <0
// [256- |no|]
