#include <stdio.h>
#include <conio.h>
  struct student{
        int rollNo;
        char section;
        double marks;
    };

int main(){
    struct student std[5]={{100,'A',86.22223}, {101,'A',86.23},{ 102,'A',86.23},{ 103,'A',86.23},{ 104,'A',86.23}};
    
    for (int i=0;i<5;i++){
        printf("\n");
        printf("\nRoll Number of student %d: %d",i+1,std[i].rollNo);
        printf("\nSection of student %d: %c",i+1,std[i].section);
        printf("\nMarks of student %d: %.2lf",i+1,std[i].marks);
    }

}