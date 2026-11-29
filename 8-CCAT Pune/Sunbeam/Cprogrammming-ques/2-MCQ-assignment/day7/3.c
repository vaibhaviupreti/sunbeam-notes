// 3)
#include<stdio.h>
int main ()
{
int i, j;
do {
i = 1, j=4; //i=1 j=4
if (--i || (j=j-4)) //--i=0 || (j=0) → 0 || 0 → false
break; // doesn't break
} while (printf("sunbeam") && i--);
printf ("%d\n", i);
return 0;
}

// iterations:_______________________________________________________
// int main ()
// {
// int i, j;
// do {
//   i = 1, j = 4;               // Step 1: i = 1, j = 4
//   if (--i || (j = j - 4))     // Step 2: --i = 0, j = 0 → if (0 || 0) = false → continue
//     break;
// } while (printf("sunbeam") && i--); // Step 3: prints "sunbeam", i becomes -1

// // Second loop starts
// i = 1, j = 4;                 // Step 4: reinitializes i = 1, j = 4 again
// if (--i || (j = j - 4))       // Step 5: --i = 0, j = 0 → if (0 || 0) = false → continue
//   break;
// while (printf("sunbeam") && i--); // Step 6: prints "sunbeam", i becomes -2

// // Third loop starts
// i = 1, j = 4;                 // Step 7: reinitializes i = 1, j = 4 again
// if (--i || (j = j - 4))       // Step 8: --i = 0, j = 0 → if (0 || 0) = false → continue
// while (printf("sunbeam") && i--); // Step 9: prints "sunbeam", i becomes -3

// // Infinite loop — values are reset each time, so it never breaks




// A)
// Prints sunbeam0
// B)
// prints sunbeam-2
// C)
// prints sunbeam 1
// D)
// prints sunbeam-1
// Answer: D