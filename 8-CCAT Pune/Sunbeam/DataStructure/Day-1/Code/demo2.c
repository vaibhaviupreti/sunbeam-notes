#include<stdio.h>
// Binary Search in C
// Binary search is a more efficient search algorithm that works on sorted arrays. 
// It repeatedly divides the search interval in half until the target value is found or the interval is empty.
int bin_search(int *arr , int key, int size)
{
    int l=0;// Initialize the left boundary of the search interval
    int r= size-1;// Initialize the right boundary of the search interval
    int mid;// Variable to store the middle index of the current search interval
    while( l <= r)// Continue searching while the left boundary is less than or equal to the right boundary
    {
        mid= (l+r) /2;// Calculate the middle index of the current search interval
        if(key == arr[mid])// Check if the key is equal to the middle element
            return mid;// If the key is found, return its index
        else if( key > arr[mid])// Check if the key is greater than the middle element
        {
            l= mid +1;// If the key is greater, adjust the left boundary to search in the right half
        }
        else if(key < arr[mid])// Check if the key is less than the middle element
        {
            r = mid-1;// If the key is less, adjust the right boundary to search in the left half
        }
    }
    return -1;//    If the key is not found, return -1
}



int main()
{
    int arr[10] = {11,22,33,44,55,66,77,88,99};
    int key;
    printf("Enter the key : ");// Enter the key to search for
    scanf("%d",&key);// Read the key from user input

    int i = bin_search(arr,key,10);// Call the bin_search function to find the index of the key in the array
    if(i < 0)// Check if the returned index is negative
    {
        printf("Key is not found...\n");// If negative, it means the key was not found in the array
    }
    else{
        printf("Key is found at %d index \n",i);// If the key was found, print its index
    }
    return 0;
}