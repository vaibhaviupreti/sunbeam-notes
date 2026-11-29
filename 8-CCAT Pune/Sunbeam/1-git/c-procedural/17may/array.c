#include <stdio.h>

int main(){
    printf("Working with array:\n");
    int arr[]={10, 20, 30, 40, 50};
    //add=>   100  104 108 112 116

    //inner address
    printf("inner address:%u\n",arr); //100 
    printf("inner address:%u\n",arr+1); //104
    // printf("inner address++:%u\n",arr++); //error:lvalue required as increment operand...  
    // lvalue should be modifiable
    
    //outer address
    printf("outer address:%u\n",&arr); //100

    //outer address +1 
    // => 100 + 1 * (scale factor * total no of elements in the array)
    // => 100 + 1 * (4 * 5)
    
    
    //block level jump
    printf("outer address +1:%u\n",&arr+1); //120=>array length = jumps 20

    // possible with pointer
    // if i store arr ie; inner address in a pointer then i can perform ptr++
    int * ptr = arr; //ptr holds 100
    printf("\narr is : %u and ptr is : %u",arr,ptr); //100 100
    ptr++; //104
    printf("\n++ptr: %u",++ptr); //108


    // ptr[1]
    printf("\nptr[1]: %d\n\n",ptr[1]); //displays value at 112-scale factor concept
    //lets say current pointer points at 0th address
    // ptr[1] => *(ptr+1) => *(ptr + 1*scale factor) => *(108 + 1*4) => *(112) => 40 //value at 112
    



}