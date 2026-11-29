// 2.
#include<stdio.h>
int main () {
int i;
int arr [5] = {1};// rest elements are automatically set to 0.
printf("\n");
for (i = 0; i < 5; i++); //; loop terminated /not executed
printf ("%d ", arr[i]); // i is not initialized yet=> "G" value
return 0;
}
// A) 1 1 1 1 1
// B) 1 0 0 0 0
// C) Compile time error
// D) garbage
// Answer: D