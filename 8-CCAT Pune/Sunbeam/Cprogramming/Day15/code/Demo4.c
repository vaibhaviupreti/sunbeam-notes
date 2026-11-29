#include<stdio.h>

//Nested struct:- Structure within another structure
struct student
{
    //body of struct
    int rollNo;//4 byte //element of struct student
    char sec;//1 byte//element of struct student
    double per;//8 byte//element of struct student
    //date of birth
    //dd-mm-yy
    //14-11-2002
    //Nested struct
    struct date
    {
        int dd; //element of Nested struct 
        int mm; //element of Nested struct 
        int yy; //element of Nested struct 
    }dob; //dob is variable of struct date and it will be treated as element of sturct student
};//end of struct
int main()
{                  //       RollNo   Sec    per       dd   mm   yy             
        struct student std={ 101  ,  'A' ,  92.23 , { 14 , 11, 2002}};//initializing the element of structure and nestred structure
        printf("\n RollNO=%d",std.rollNo);//accessing the ele of struct student
        printf("\n Sec=%c",std.sec);//accessing the ele of struct student
        printf("\n Per=%.2lf",std.per);//accessing the ele of struct student
        ////accessing the elements of nested struct date
        printf("\n Date of birth=%d-%d-%d",std.dob.dd,std.dob.mm,std.dob.yy); //dd-mm-yy
}                                                                               //14-11-2002