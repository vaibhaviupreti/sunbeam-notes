#include<stdio.h>
#include<stdlib.h>

//dynamic memory allocation
//realloc:- resize(grow or shrinc) the dynamic memroy at run time.
int main()
{
   // int arr[5]={10,20,30,40,50};//static array=>for static array memory will be
    //allocated by compiler in stack section and
    // compiler will deallocate (free) the memory here.
    //Note:-We can not grow or shrink the size static array at run time

    //Q. Allocate dynamic memory for 5 int ele and later grow the dynamic memory by 2 elements total 5+2=>7 ?
    //void *malloc(size_t _Size)
    int * ptr= (int *)malloc(5*sizeof(int));//5*4=>20 byte// 5*sizeof(int) => 5*4=>20 byte
    //1. malloc() will allocate the dynamic memory in heap section as per 
    // input given 
    //2. it will initialize the dynamic memory with garbage value
    //3. it will return the address of dynamic block(dynamic memory) in the
    //form of void pointer

    ptr[0]=10;
    ptr[1]=20;    
    ptr[2]=30;
    ptr[3]=40;
    ptr[4]=50;

    for(int i=0;i<5;i++)
    {
        printf("\n dynamic array ele=%d",ptr[i]);

    }
    //void *realloc(void *_Memory, size_t _NewSize)
     ptr=(int *)realloc(ptr,7*sizeof(int));//resize=>grow 
     //Note:- When we use the realloc function to resize the 
     //dynamic block the previous data will not be lost
    printf("\n After resize...!\n");
    ptr[5]=60;
    ptr[6]=70;
    for(int i=0;i<7;i++)
    {
        printf("\n dynamic array ele=%d",ptr[i]);

    }

    //Note:- In case of dynamic memory allocation dev/programmer/user is responcible
    //for allocating the meory and it is job of dev/programmer/user to deallocate(free)
    //the dynamic memory.
    //free()
    free(ptr);//free function release the dynamic memory whos base address is stored in
    //ptr pointer, to avoid the memory leakage.


}