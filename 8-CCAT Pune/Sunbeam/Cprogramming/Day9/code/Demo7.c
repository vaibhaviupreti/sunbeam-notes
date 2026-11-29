#include<stdio.h>
//passing array to the function
//Note:- array passed to the function is always pass by address
//case 1
void display(int arr[])//pass by address HERE arr is pointer
{
    for(int i=0;i<5;i++)
        printf("\n array ele=%d", arr[i]);//array notation
    printf("\n size of array=%d",sizeof(arr));//8 => pointer                  
}    

//case 2
void print(int * ptr)//call by address ptr=100
{

    for(int i=0;i<5;i++)
        printf("\n array ele=%d", ptr[i]);//array notation
}
int main()
{
            // [0]   [1] [2] [3] [4]    
    int arr[5]={10 , 20 ,30 ,40 ,50}; //initializers list
           //  100   104 108 112 116   
   // display(arr);//array name=> base address=> address of 1st ele of array
    printf("\n size of array=%d",sizeof(arr));//5*4=> 20 BYTE
    print(arr);
}