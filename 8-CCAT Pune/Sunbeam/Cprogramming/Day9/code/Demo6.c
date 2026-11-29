#include<stdio.h>

int main()
{
            // [0]   [1] [2] [3] [4]    
    int arr[5]={10 , 20 ,30 ,40 ,50}; //initializers list
           //  100   104 108 112 116   
    int * ptr=arr;//100
    //arr will store the base address in pointer to array ptr

    printf("\n *ptr=%d",*ptr);//10
    printf("\n *(ptr+1)=%d",*(ptr+1));
    //100+1*scale factor=> 100+1*4=> 104=> *(104)=> 20
    printf("\n *(ptr+2)=%d",*(ptr+2));//*(108)=> 30
    printf("\n *(ptr+3)=%d",*(ptr+3));//*(112)=> 40
     printf("\n *(ptr+4)=%d",*(ptr+4));//*116=>50
    

}