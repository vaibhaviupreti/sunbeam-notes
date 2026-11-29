#include <stdio.h>
#include<string.h>
// Global structure 
struct Employee
{
    //structure members
    char name[20]; //20 bytes 
    int empid; // 4 
    float salary; // 4 
};
void acceptRecord(struct Employee *ptr)
{
    printf("Name : "); 
    scanf("%s",ptr->name); 
    printf("Empid : "); 
    scanf("%d",&ptr->empid); 
    printf("Salary : "); 
    scanf("%f",&ptr->salary); 
}
void printRecord(struct Employee *ptr)
{
    printf("Name : %s\n",ptr->name); 
    printf("Empid : %d\n",ptr->empid); 
    printf("Salary : %.2f\n",ptr->salary); 
}
int main()
{   
    struct Employee emp; 
    // struct Employee  : Data-type 
    // emp : variable / object 
    acceptRecord(&emp);
    emp.salary = 0.0f;  
    printRecord(&emp); 
    
    return 0;
}