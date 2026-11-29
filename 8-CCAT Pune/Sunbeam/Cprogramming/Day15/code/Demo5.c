#include<stdio.h>

//struct:- user defined
//slack byte/ padding byte
struct student
{
    //body of struct
    int rollNo;//4 byte //element of struct student
    char sec;//1 byte//element of struct student
    double per;//8 byte//element of struct student
};//end of struct
//4+1+8=13 byte

int main()
{
    struct student std;
    printf("\n size of struct student variable=%d",sizeof(std)); //16 byte in multiple of 4 when # pragma pack(1) not given
}