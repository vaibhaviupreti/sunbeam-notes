// 1. What will be the O/P of the following code?
#include<stdio.h>
int main()
{
	int arr[8] = {1,2,3,4,5,6,7,8};
	printf("%d",(arr+1)[3]); //(arr+1)[3] = *(arr+1+3) = arr[4] = 5.
}
// Answers
// 1. 3
// 2. 4
// 3. 5-Answer
// 4. Compile Error


// // concepts:
// Pointer Arithmetic: 
// arr+1 points to arr[1]; 
// (arr+1)[3] is *(arr+1+3) = arr[4].