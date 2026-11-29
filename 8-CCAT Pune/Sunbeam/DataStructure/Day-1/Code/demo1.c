#include<stdio.h>

// Linear Search in C
// Linear search is a simple search algorithm that checks every element in the array until it finds the target value 
// or reaches the end of the array.
int linear_search (int arr[] , int key , int size)
{
    int i;
    for(i=0 ; i < size ; i++)// Loop through each element in the array
    {
        if(key== arr[i])// Check if the current element is equal to the key
        {
            return i;// If the key is found, return its index
        }
    }
    return -1;// If the key is not found, return -1
}



int main()
{
    // Example usage of linear search
    int arr[5] = {10 , 20 , 30 , 40, 50};

    int key= 40;// The value we want to search for in the array
    // Call the linear_search function to find the index of the key in the array
    int i= linear_search(arr ,key , 5);//
    if( i < 0)// Check if the returned index is negative
    {
        printf("Key is not found..\n");// If negative, it means the key was not found in the array
    }
    else{
        printf("key is present at %d index \n",i);// If the key was found, print its index
    }

    return 0;
}