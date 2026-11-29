#include<stdio.h>
#pragma pack(1)
//struct:- user defined
struct student
{
    //body of struct
    int rollNo;//4 byte //element of struct student
    char sec;//1 byte//element of struct student
    double per;//8 byte//element of struct student
};//end of struct

int main()
{

    //gather the 3 students info
    
    //int arr[5];//array of int
    struct student std[3]={{101,'A',92.23 },  {102,'B',95.34},  {103, 'C' , 97.57}}; //array of struct
                       //     [0]                [1]                  [2]
                       //sudent1 info         sudent2 info        sudent3 info   


    for(int i=0;i<3;i++)//0+1=>1+1=>2
    {
        printf("\nStudent Info \n ");
        
        printf("Enter RollNO=");
        scanf("%d",&std[i].rollNo);
        
        printf("Enter Section=");
        scanf("%*c%c",&std[i].sec);
        
        printf("Enter Per=");
        scanf("%lf",&std[i].per);
    }                    
    for(int i=0;i<3;i++)//0+1=>1+1=>2
    {
        printf("\nStudent Info \n ");

        printf(" Roll NO=%d",std[i].rollNo);
                           //std[0].rollNO => 101
                           //std[1].rollNO => 102
                           //std[2].rollNO => 103
        printf("\n Sec=%c",std[i].sec);
                           //std[0].sec => 'A' 
                           //std[1].sec => 'B' 
                           //std[2].sec => 'C'
        printf("\n Per=%lf",std[i].per);
                            //std[0].per => 92.23
                            //std[1].per => 95.34
                            //std[2].per => 97.57
    }                   

}
