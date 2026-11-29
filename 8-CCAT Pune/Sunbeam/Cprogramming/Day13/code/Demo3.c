#include<stdio.h>
#include<stdlib.h>
//dynamic memory allocation
//calloc()
int  main()
{

     //Q. Allocate dynamic memory for 5 int ele(calloc()) ?
    //void *calloc(size_t _NumOfElements, size_t _SizeOfElements)
    int *ptr= (int *)calloc(5,sizeof(int));

    //1. calloc() will allocate the dynamic memory in heap section as per 
    //      2 input given 
    //2. it will initialize the dynamic memory with zero(0) value
    //3. it will return the address of dynamic block(dynamic memory) in the
    //form of void pointer
    for(int i=0;i<5;i++)
    {
        printf("\n dynamic array ele=%d",ptr[i]);

    }

    ptr[0]=10;
    ptr[1]=20;
    ptr[2]=30;
    ptr[3]=40;
    ptr[4]=50;

    printf("\n after modification of dynamic memory...!\n");
    for(int i=0;i<5;i++)
    {
        printf("\n dynamic array ele=%d",ptr[i]);

    }

    //free
    free(ptr);//free function release the dynamic memory whos base address is stored in
    //ptr pointer, to avoid the memory leakage.
    

}