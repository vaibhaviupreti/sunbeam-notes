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


void accept(struct student* ptr) //pass by address
{

    printf("\n Enter RollNo=");
    scanf("%d",&ptr->rollNo);
    printf("\n Enter Sec=");
    scanf("%*c%c",&ptr->sec);
    printf("\n Enter per=");
    scanf("%lf",&ptr->per);
}
void display(struct student std)//pass by value
{

    printf("\n Roll No=%d ",std.rollNo);
    printf("\n Sec=%c ",std.sec);
    printf("\n Per=%.2lf",std.per);
}

int main()
{
    //Q. Write 2 functions called accept to read the data for struct elements and display() to
    //print the structure elements?
    struct student std;
    accept(&std); //pass by address
    display(std); //pass by value
    
}