#include <stdio.h>
int main ()
{
float f = 2.9; 
int i = (int)f; 

// printf ("%*dsunbeam",5, 5);

printf ("\n%-*dhi", i+2, i); //(reserve i+2=2+2 spaces for i=>print i and remaining 3 are spaces after that)

printf ("%4.3f \n", 25856.2); // %8.6f: Prints float, 8 width, 6 decimals, right-justified (spaces before).
return 0;
} 

// A) 2 0.900000 - answer
// B) 2.9 0.9
// C) 2 0
// D) compile time error


// concepts used here:
// %d used to print integer value
// * takes 1st arg to reserve spaces for a number(by default it is right justified _____x)
// Right justified _____x | left justified: x____ 
// - means to force it to be left justified. 