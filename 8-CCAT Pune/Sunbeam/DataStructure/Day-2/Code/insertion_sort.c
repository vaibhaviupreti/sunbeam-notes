#include<stdio.h>
#define SIZE 5

void insertion_sort(int arr[],int size);
void print_arr(int arr[],int size);
int main()
{
    //int arr[SIZE] = {55,44,33,22,11};
    int arr[SIZE] = {11,22,33,44,55};
    
    print_arr(arr,SIZE);
   insertion_sort(arr,SIZE);
    printf("After sort..\n");
    print_arr(arr,SIZE);

    return 0;
}

void insertion_sort(int arr[],int size)
{
    int i,j,key;
    int comp=0;
    int itr=0;
    for(i=1; i<size ; i++)
    {
        comp++;
        j= i-1;
        key=arr[i];
        while( j >= 0  && key < arr[j])
        {
            itr++;
            arr[j+1]=arr[j];
            j--;
        }
        arr[j+1] = key;
    }
    printf("Comp : %d Itr : %d \n",comp,itr);
}

//----------------------------------------------------
void print_arr(int arr[],int size)
{
    for(int i=0 ; i < size ; i++)
    {
        printf(" %d ",arr[i]);
    }
    printf("\n");

}
//-----------------------------------------------------
