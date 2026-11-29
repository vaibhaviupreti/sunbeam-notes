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
    //Note:- typedef is not ok(not allowed) for nested structure  => leads to compile time error
    typedef struct date
    {
        int dd; //element of Nested struct 
        int mm; //element of Nested struct 
        int yy; //element of Nested struct 
    }dob;  //compile time error
};

int main()
{

}