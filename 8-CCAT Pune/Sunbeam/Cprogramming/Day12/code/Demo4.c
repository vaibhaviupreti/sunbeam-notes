#include<stdio.h>

//2-D array IMP formulae
int main()
{
                //100  <= add
    int arr[3][3]={10,20,30,  600,700,800,  11,22,33};//3*3=>9
       // 3*3       row[0]     row[1]         row[2]

    printf("\n arr=>%u",arr);//100
    printf("\n arr+1=>%u",arr+1);//112//arr+1*(scalefactor* No. of col)
    
    printf("\n *arr=>%u",*arr);//100
    printf("\n *arr+1=>%u",*arr+1);//104 //InnerAdrres+1*(scale factor)
    printf("\n &arr=>%u",&arr);//100
     printf("\n &arr+1=>%u",&arr+1);//BLOCK LEVEL OUTER ADDRESS+1*(SCALE FACTOR * TOTAL NO OF ELE)
     //100+1*(4*9)=> 136
}