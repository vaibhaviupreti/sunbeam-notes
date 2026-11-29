#include<stdio.h>
#define SIZE 8
#define SWAP(a,b,type) {type t=a; a=b; b=t;}

//------------------------------------------------------
void display_array_elements(int *p)
{
	// This function displays the elements of an array
    int i;
    for(i=0;i<SIZE;i++)
        printf("%4d",p[i]);
}
//------------------------------------------------------
//
void quick_sort(int a[], int left, int right)
{
	int i = left, j = right;
	if(left >= right)
		return;
	
	while(i < j)//loop until the indices i and j cross
	{
		while(i<=right && a[i]<=a[left])// Move i to the right until we find an element greater than the pivot
		{
			i++;// Move i to the right until we find an element greater than the pivot
		}
		while(a[j]>a[left])// Move j to the left until we find an element less than or equal to the pivot
		{
			j--;// Move j to the left until we find an element less than or equal to the pivot
		}

		if(i < j)// If the indices have not crossed, swap the elements
		{
			SWAP(a[i], a[j], int);// Swap the elements at indices i and j
		}
	}
	SWAP(a[left], a[j], int);// Swap the pivot element with the element at index j
	quick_sort(a, left, j-1);// Recursively sort the left partition
	quick_sort(a, j+1, right);// Recursively sort the right partition

}//end of quick_sort function

int main()
{
    int arr[SIZE]={7,1,15,6,3,34,12,23};
    printf("Before Sort state of an array is \n");
    display_array_elements(arr);
    
    quick_sort(arr,0,7);
    
    printf("After Sort state of an array is \n");
    display_array_elements(arr);
}