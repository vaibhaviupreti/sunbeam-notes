#include <stdio.h>
#include <string.h>

// 1st
//user def data type:declaration
struct Employee 
{
    int id;
    char deptt[30];
};
//using it afterwards
struct Employee e1,e2;


// 2nd: declaring and using it at the same time
struct Student
{
    int id;
    char name[30];
    float marks;
} std1, std2;


int main(){
    printf("hi");
    // using it in main
    struct Student harry,ravi,shubham;

    // accessing struct--1
    harry.id=100; //structure member operator
    ravi.marks=200;
    // e2.deptt="IT"; //not a modifiable value
    strcpy(e2.deptt,"IT"); //copy string to e2.deptt

    printf("\nid harry: %d",harry.id);
    printf("\nmarks - ravi: %lf",ravi.marks);
    printf("\ndeptt name is: %s",e2.deptt);

    // accessing struct--2
    // struct student
    
    return 0;
}