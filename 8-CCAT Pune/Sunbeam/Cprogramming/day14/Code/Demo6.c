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
//sizeof struct=sum size of datatype of strcut elements
//sizeof struct student= 4+1+8=> 13 byte

int main()
{


    // //Gather the 2 Student's info ?
    // // Students info=>
   
    int num1;//num1 is variable of type int

    //To create the variable of struct student
     
    // struct nameof_Struct name_of_var={values};
    struct student std1={101,'A',92.23};//std is variable of struct student, it's elements rollNo,sec,per
    //are been initialized with 101, 'A' ,92.23 respectively 
     //Q. How to access the elements of struct ?
    //struct_variable.name_of_elements_of_struct
    printf("\n Student 1 info\n");
    printf("\n rollNo=%d",std1.rollNo);
    printf("\n sec=%c",std1.sec);
    printf("\n per=%.2lf",std1.per);
    
    struct student std2={102,'B',95.34};

    printf("\n Student 2 info\n ");
    printf("\n RollNo=%d",std2.rollNo);
    printf("\n Sec=%c",std2.sec);
    printf("\n Per=%.2lf",std2.per);

    printf("\n size of struct student=%d",sizeof(struct student));//13 byte => 16 byte => multiple of 4=>without #pragma pack(1)
                                                                //13 byte => with #pragma pack(1)
    // int num1,num2,num3;
    // int arr[3];

    // //Gather the Student's info ?
    // // Students info=>
    // int rollNo;
    // char Sec;
    // double Per;

    // printf("\n Enter the Student's RollNO=");
    // scanf("%d",&rollNo);
    
    // printf("\n Enter the Student's Sec=");
    // scanf("%c",&Sec);

    
    // printf("\n Enter the Student's Per=");
    // scanf("%lf",&Per);


    // printf("\n Roll No=%d",rollNo);
    // printf("\n Sec=%c",Sec);
    // printf("\n Per=%.2lf",Per);

    // int rollNO1;
    // char Sec1;
    // double Per1;


}