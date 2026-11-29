#include<stdio.h>

//1d array pointer notation
int main()
{

    int arr[]={10 , 20 , 30 , 40 , 50 };
    //add=>   100  104   108  112   116

    // printf("\n arr=%u",arr);//arr=> name of array => base address => 1st ele add
    // printf("\n arr+3=%u",arr+3);//112 address
    // printf("\n *(arr+4)=%d",*(arr+4));//*(116)=> 50

    // arr+1; 104
    &arr+1; //105 or 104 or 101
    printf("\n arr=%u",arr);//100 => inner add
    printf("\n arr+1=%u",arr+1);//104
    printf("\n &arr=%u",&arr);//100 => outer add
    printf("\n &arr+1=%u",&arr+1);// 105 or 104 or 101
    /*
        outer address
        =&arr+1
        =100 + 1 *(scale factor * total number of ele in an array);
        =100+1*(4*5)
        =120
    */
    
    /*
        Inner address
        =arr+1
       =100 + 1*scale factor
       =100+4
       =104

       =arr+2
       =100+2*4
       =108

       =arr+3
       =100+3*4
       =112

       =arr+4
       =100+4*4
       =116
    */     
    
}