#include<stdio.h>
#pragma pack(1)
//pointer to structure
struct student
{
    //body of struct
    int rollNo;//4 byte //element of struct student
    char sec;//1 byte//element of struct student
    double per;//8 byte//element of struct student
};//end of struct

int main()
{
    struct student std={101,'A',92.23};//std is varable of struct student
    struct student* ptr=&std;//ptr is pointer to struct student and it is holding an address of std varable of struct student

    // Q How to access the structure elements using pointer to srtucture (here ptr) ?
    // ans:-
        // pointer->element_name
        printf("\n Roll No=%d", ptr->rollNo);
        printf("\n Sec=%c",ptr->sec);
        printf("\n Per=%.2lf",ptr->per);

}