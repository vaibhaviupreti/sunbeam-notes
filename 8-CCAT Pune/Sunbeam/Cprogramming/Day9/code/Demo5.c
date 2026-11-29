#include<stdio.h>

int main()
{
            // [0]   [1] [2] [3] [4]    
    int arr[5]={10 , 20 ,30 ,40 ,50}; //initializers list
            // [0]   [1] [2] [3]   [4]  
    int arr1[]={11,  22, 33, 44,  55};//ok
    // int arr2[];//not ok //error
                //[0] [1]   [1]  [3]  [4]
    int arr3[5]={100, 200, 300           }; //partial initialization of array
    //Note:- when we initialize an array partialy then uninitialized elements
    //of an arry will be initialized with value Zero(0)
    // for(int i=0;i<5;i++)

    //     printf("\n arra ele=%d",arr[i]);

    //  for(int i=0;i<5;i++)

    //     printf("\n arr1 ele=%d",arr1[i]);   

    for(int i=0;i<5;i++)
        printf("\n arr1 ele=%d",arr3[i]);  ////array notation

    
}