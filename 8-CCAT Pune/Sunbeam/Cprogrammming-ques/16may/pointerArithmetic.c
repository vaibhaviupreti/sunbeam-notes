// Pointer - Scale factor and pointer arithmetic

#include <stdio.h>

int main(){
    int a=10;
    int * ptr = &a;
    //size of the pointer : depends on compiler type 
    printf("Size of the pointer: %d\n",sizeof(ptr));

    // Scale factor: size of data type of the pointer
    printf("Size of pointer(ptr) data type: %u\n",sizeof(int));
    
    printf("first address of pointer ptr: %u\n",ptr);
    printf("scale factor of pointer ptr+1: %u\n",ptr+1);
    printf("scale factor of pointer ptr+2: %u\n",ptr+2);
}

// notes: 
// formula used here is:
// ptr+n = ptr+n * scale factor of pointer
// ptr+1 = 100+1 * sizeof(int) //100(let memory location)