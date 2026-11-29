#include<stdio.h>

//1-D array Pointer notation
int main()
{
    //Index=>  0    1     2   3   4
    int arr[]={10 , 20 , 30 , 40 , 50 };
    //add=>   100  104   108  112   116

    arr+1;//arr+1; => 104 
    //arr++;//not ok
    arr+1;//ok
    int * ptr=arr;//100
    ptr++;//ok//ptr=ptr+1 =>104

    printf("\nptr[1]=> %d",ptr[1]);//ptr[1]=>*(ptr+1) =>*(ptr+1*Scale factor)
                           //*(104+1*4)=> *(108) => 30  
    //Note:- Internally array notation will be resolved by pointer
    //notation.          
    
    printf("\n2[arr]=> %d",2[arr]);//30 //2[arr]=>arr[2]
    printf("\n2[arr+2]= %d",2[arr+2]);//50//2[arr+2]=>2[100+2*4]
                                    //=>2[108]=>108+2*4 =>*(116)=>50




}