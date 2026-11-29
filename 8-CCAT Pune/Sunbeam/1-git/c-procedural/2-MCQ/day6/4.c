// 4)
#include<stdio.h>
enum colors {red=-2, white, yellow, blue}; // red=-2, white=-1, yellow=0, blue=1
int main ()
{
enum colors pink;
pink = (red + yellow, red + white); // pink = red + white
enum colors orange;
orange = (red + yellow),(red + white);// orange = red + yellow
printf ("%d %d %d %d\n", orange, pink, yellow, white);
return 0;
}
// A) -6 -5 -4 -3
// B) Error: Expected ‘(‘
// C) -1 3 0 -1
// D) -2 -3 0 -1 
// Answer: D

// trick:
// Comma keeps the last guy.(a+b,c+d)=>keeps c+d