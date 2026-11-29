// 3.
#include<stdio.h>
int main () {
int i; //i=G
float arr [5] = {1.2, 2.2, 3.1, 4.4, 5.5}; //float array arr
for (i = 0; i < 5; i++) { //i=0
// if(arr[i] % 2.0f == 0) //compile time err
printf ("%0.2f ", arr[i]);
continue;
}
return 0;
}
// A) 2.20, 4.40
// B) Runtime error
// C) 1.2, 2.2, 3.1, 4.4, 5.5
// D) Compile time error
// Answer: D

// % works only with integer type
//compile time error

// solve this question if array was a integer array:
