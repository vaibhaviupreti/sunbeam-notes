// 3. 
#include<stdio.h>
int main()
{
	int i;
	int arr[5]={1,2,3,4,5};
	*arr+=*(arr+3)-2[arr];
	for (i = 0; i < 5; ++i)
	{
		printf("\t%d,",arr[i]);
	}
}
// Answers
// 1. 2,2,3,4,5 - ans
// 2. 1,2,3,4,5
// 3. Compile time error
// 4. 3,3,3,4,5