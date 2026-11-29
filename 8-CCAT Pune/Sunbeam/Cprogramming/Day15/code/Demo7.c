#include<stdio.h>

//bit- field:- memory optimization
struct student
{
    int rollNo:5;// 5 bits
    unsigned int makrs:4; //4 bits
    // float m:5;//not ok as Cannot store floating point values
};

int main()
{

    struct student std={14,7};
    printf("\n roll No=%d",std.rollNo);
    printf("\n marks=%d", std.makrs);

    printf("\n Enter the value for marls=");
    //scanf("%d",&std.makrs);//taking the address of a bit field is not allowed

}