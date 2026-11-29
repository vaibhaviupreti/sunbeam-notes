// 4.
#include <stdio.h>
int main () {
int arr [] = {1, 2, 3, 4}; //declared array
int *p = arr; //p points to base address
printf ("%d, ", p[2] + arr[1]); //p[2] + arr[1]=>3+2=5
p++; //points to arr[1]
printf ("%d", *(p+2)); //arr[3]= 4
return 0;
}
// A) 2, 1
// B) 3, 2
// C) 5, 4
// D) Array out of bound
// Answer: C

// key takeaways:
// p[2] means *(p + 2) or arr[2]
// p[2] + arr[1]=>3+2=5