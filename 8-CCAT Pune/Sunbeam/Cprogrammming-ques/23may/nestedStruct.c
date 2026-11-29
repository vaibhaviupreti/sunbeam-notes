#include <stdio.h>
#include <conio.h>
  struct student{
        int rollNo;
        char section;
        double marks;
        struct dob
        {
            /* data */
            int dd;
            int mm;
            int yy;
        }dob;
        
    };

int main(){
    struct student std[5]={{100,'A',86.22223,{10,05,2024}}, {101,'A',86.23,{10,05,2024}},{ 102,'A',86.23,{10,05,2024}},{ 103,'A',86.23,{10,05,2024}},{ 104,'A',86.23,{10,05,2024}}};

    printf("dob of first student is: %d-%d-%d",std[0].dob.dd,std[0].dob.mm,std[0].dob.yy);
}