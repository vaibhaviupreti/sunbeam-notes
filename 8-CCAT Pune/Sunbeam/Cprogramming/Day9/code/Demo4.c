#include<stdio.h>
//array:-

// Note:- you can not resize(grow or shrink ) size of static array 
// at runtime
int main()
{

    //Why array?

    //int num1, num2, num3, num4, num5;
     // data_type array_name[size]; array declaration
    int arr[5];//compiler would allocated the memory for 5*4=> 20 bytes  int stack section
    //and initialized an array elements with garbage value
   
    //Q. How to access an array elemnt
    
    // array_name[intdex]
    printf("\n 1st lele of array=%d", arr[0]); //accessing the 1st ele of array
    printf("\n 1st lele of array=%d", arr[1]); //accessing the 2nd ele of array
    printf("\n 1st lele of array=%d", arr[2]); //accessing the 3rd ele of array
    printf("\n 1st lele of array=%d", arr[3]); //accessing the 4th ele of array
    printf("\n 1st lele of array=%d", arr[4]); //accessing the 5th ele of array
    //array notation
    arr[0]=10;
    arr[1]=20;
    arr[2]=30;
    arr[3]=40;    
    arr[4]=50;

    //array strats with index 0 and ends at index size-1 
// Checking array bounds is the responsibility of the programmer (range of array index)

              //5<5=>0
    for(int i=0; i<5 ; i++)//0+1=>1+1=>2   . . . 4+1=5
    {
        printf("\n arr ele=%d",arr[i]);////array notation
                                //arr[0]=> 10
                                //arr[1]=> 20
                                //arr[2] => 30
                                //arr[3] => 40

                                //arr[4]=> 50
    }

    
    // for(int i=0;i<50;i++)
    // {
    //     printf("\n Enter teh value for num1=");
    //      scanf("%d",&num1);
    // }
    // //Q. Enter the value for all the variables above and prit 
    // //their value?
    // printf("\n Enter teh value for num1=");
    // scanf("%d",&num1);
    // printf("\n Enter teh value for num2=");
    // scanf("%d",&num2);
    // printf("\n Enter teh value for num3=");
    // scanf("%d",&num3);
    // printf("\n Enter teh value for num4=");
    // scanf("%d",&num4);
    // printf("\n Enter teh value for num5=");
    // scanf("%d",&num5);
}