#include<stdio.h>
#define SIZE 5

//#define SWAP(a,b,type)  {temp = a; a = b; b = temp;}


void efficient_bubble_sort(int arr[], int size);
void bubble_sort(int arr[], int size);
void print_arr(int arr[],int size);
int main()
{
    int arr[SIZE] = {55,44,33,22,11};
    //int arr[SIZE] = {11,22,33,44,55};
    
    print_arr(arr,SIZE);
    efficient_bubble_sort(arr,SIZE);
    //bubble_sort(arr,SIZE);
    printf("After sort..\n");
    print_arr(arr,SIZE);

    return 0;
}
//----------------------------------------------------

void efficient_bubble_sort(int *arr, int size)
{
    // This function implements an efficient version of bubble sort
    // It uses a flag to check if the array is already sorted
    // If no swaps are made during a pass, the array is considered sorted
    // and the algorithm can terminate early, improving performance
    int i,j;
    int comp=0;
    int itr=0;
    int flag=0;// Flag to check if array is sorted
    for(i=0 ; i < size -1 ; i++)// Outer loop for bubble sort
    {
        comp++;//Comparison count used to count the number of comparisons made
        for(j=0 ; j < size -1 - i; j++)
        {
            itr++;
            if(arr[j] > arr[j+1])
            {
                //SWAP(arr[j],arr[j+1],int);
                int temp = arr[j];
                arr[j]   = arr[j+1];
                arr[j+1] = temp;
                flag=1; //arr is not sorted
                // If a swap is made, set the flag to indicate that the array is not sorted
            }
        }
         if(flag == 0)// If no swaps were made, the array is sorted
        {
            break;// No need to continue sorting
            // The array is already sorted, so we can exit early
        }
    }
    printf("Comp : %d Itr : %d \n",comp,itr);

}
//-----------------------------------------------------
void bubble_sort(int arr[], int size)
{
    // This function implements the basic bubble sort algorithm
    // It repeatedly steps through the list, compares adjacent elements,
    // and swaps them if they are in the wrong order
    int i,j;
    int comp=0;// Comparison count
    int itr=0;// Iteration count
    //
    for(i=0 ; i < size -1 ; i++)// Outer loop for bubble sort
    { 
        comp++;
        for(j=0 ; j < size -1 - i; j++)// Inner loop for bubble sort
        {
            itr++;
            if(arr[j] > arr[j+1]) // Compare adjacent elements
            // If the current element is greater than the next element, swap them   
            {
                int temp = arr[j];
                arr[j]   = arr[j+1];
                arr[j+1] = temp;
            }
        }
    }
    // After the outer loop completes, the array is sorted
    // Print the number of comparisons and iterations made during the sorting process
    printf("Comp : %d Itr : %d \n",comp,itr);
}
//-----------------------------------------------------
void print_arr(int arr[],int size)
{
    for(int i=0 ; i < size ; i++)
    {
        printf(" %d ",arr[i]);
    }
    printf("\n");

}
//-----------------------------------------------------