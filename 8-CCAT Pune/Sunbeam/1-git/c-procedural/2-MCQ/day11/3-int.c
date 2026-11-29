#include<stdio.h>
int main () {
int i; 
int arr [5] = {1.2, 2.2, 3.1, 4.4, 5.5}; //int array arr
for (i = 0; i < 5; i++) { 
if(arr[i] % 2 == 0)
 printf ("%0.2f ", arr[i]); //expects double 
// printf (" %d\t", arr[i]); //2 4
continue;//redundant :because will happen anyway
}
return 0;
}


// %0.2f means print a floating-point number with 2 digits after the decimal point (rounded if needed).