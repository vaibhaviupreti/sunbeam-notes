// 5.
#include <stdio.h>
int main () {
int arr [] = {1, 2, 3, 4, 5}; //declared array:cannot change size later
int *p = arr; //pointer p has 100(base address of array)
*(p + 3) += *(p + 1) + *(p + 2); //arr[3]=>9
printf ("%d", arr [3]); //display 9
return 0;
}
// A) 7
// B) 5
// C) 4
// D) 9
// Answer: C

// arr:pointer to the first elem
// &arr:pointer to the whole array

//*(p + n) accesses the nth element of the array (arr[n]).
// *(p + 3) += *(p + 1) + *(p + 2);
// arr[3]=arr[3]+ (arr[1]+arr[2])
// arr[3]=4+2+3=>9