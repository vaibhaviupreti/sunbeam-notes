#include<stdio.h>
#define SIZE 5

// Selection Sort in C
// Selection sort is a simple sorting algorithm that divides the input array into two parts
// - a sorted part and an unsorted part. It repeatedly selects the smallest (or largest) element from the unsorted part
// and moves it to the end of the sorted part until the entire array is sorted.

void selection_sort(int arr[], int size);
void print_arr(int arr[] , int size);
int main()
{
    int arr[SIZE] = {55,44,33,22,11};
    
    print_arr(arr,SIZE);// Print the array before sorting
    selection_sort(arr,SIZE);// Call the selection_sort function to sort the array
    printf("After sort..\n");
    print_arr(arr,SIZE);// Print the array after sorting

    return 0;
}
//----------------------------------------------
void selection_sort(int arr[], int size)
{
    // Selection sort algorithm implementation
    int i,j;
    int comp=0;// Counter for comparisons
    int itr=0;// Counter for iterations
    for(i=0 ; i < size-1 ; i++)// Loop through each element in the array except the last one
    {
        comp++;// Increment the comparison counter
        for(j = i+1 ; j < size ; j++)
        {
            itr++;// Increment the iteration counter
            if(arr[i] > arr[j])// Compare the current element with the next elements
            {
                // If the current element is greater than the next element, swap them
                int temp = arr[i];
                arr[i]   = arr[j];
                arr[j]   = temp;
            }
        }
    }
    printf("Copm : %d itr : %d \n",comp,itr);
}

//-----------------------------------------------
// Function to print the array
// This function takes an array and its size as input and prints the elements of the array.
void print_arr(int arr[] , int size)
{
    int i;
    for(i=0 ; i < size ; i++)
    {
        printf(" %d ",arr[i]);
    }
    printf("\n");
}