#include<stdio.h>
#define SIZE 8
#define SWAP(a,b,type) {type t=a; a=b; b=t;}
//------------------------------------------------------
void display_array_elements(int *p)
{
    int i;
    for(i=0;i<SIZE;i++)
        printf("%4d",p[i]);
}
//------------------------------------------------------
void merge_sort(int a[], int left, int right)
{

	int cnt=right-left+1;// Count of elements in the current segment
	int mid=(left+right)/2; // Calculate the midpoint of the current segment
	int i=left;// Initialize the left index
	int j=mid+1;// Initialize the right index
	int k=0;// Initialize the index for the temporary array
	int *tmp;// Temporary array to hold the merged elements

	if(left>=right)// If the segment has one or no elements, it is already sorted
		return;// Return from the function
		
	merge_sort(a, left, mid);// Recursively sort the left segment
	merge_sort(a, mid+1, right);// Recursively sort the right segment
	
	tmp = (int*)malloc(cnt*sizeof(int));// Allocate memory for the temporary array
	
	while(i<=mid && j<=right)// While both segments have elements to compare
	{
		tmp[k++] = a[i] < a[j] ? a[i++] : a[j++];// Compare elements from both segments and add the smaller one to the temporary array
	}

	while(i<=mid)// If there are remaining elements in the left segment
	{
		tmp[k++] = a[i++];// Add the remaining elements from the left segment to the temporary array
	}

	while(j<=right)//	
	{
		tmp[k++] = a[j++];// Add the remaining elements from the right segment to the temporary array
	}

	memcpy(a+left, tmp, cnt*sizeof(int));// Copy the merged elements from the temporary array back to the original array
	free(tmp);// Free the memory allocated for the temporary array

}//end of merge_sort function

int main()
{
    int arr[SIZE]={7,1,15,6,3,34,12,23};
    printf("Before Sort state of an array is \n");
    display_array_elements(arr);
    
    merge_sort(arr,0,7);
    
    printf("After Sort state of an array is \n");
    display_array_elements(arr);
}