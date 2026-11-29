#include<stdio.h>
#include<stdlib.h>

//dynamic memory allocation
//Dangling Pointer
int main()
{
   // int arr[5]={10,20,30,40,50};//static array=>for static array memory will be
    //allocated by compiler in stack section and
    // compiler will deallocate (free) the memory here.
    //Note:-We can not grow or shrink the size static array at run time

    //Q. Allocate dynamic memory for 5 int ele ?
    //void *malloc(size_t _Size)
    int * ptr= (int *)malloc(5*sizeof(int));//5*4=>20 byte// 5*sizeof(int) => 5*4=>20 byte
   
    ptr[0]=10;
    ptr[1]=20;    
    ptr[2]=30;
    ptr[3]=40;
    ptr[4]=50;

    for(int i=0;i<5;i++)
    {
        printf("\n dynamic array ele=%d",ptr[i]);

    }
    free(ptr);
    //here dynamic memory has beed freed but pointer ptr still holding an address of 
    //released memory hence ptr will called as dangling pointer
    //In Linux if we peform read/ write operation with dangling pointer it leads to 
    //segmentation fault
}