#include <stdio.h>
#include <string.h>
// Global structure
struct Employee
{
    // structure members
    private: 
    char name[20]; // 20 bytes
    int empid;     // 4
    float salary;  // 4
    public: 
    void acceptRecord()
    {
        printf("Name : ");
        scanf("%s", name);
        printf("Empid : ");
        scanf("%d", &empid);
        printf("Salary : ");
        scanf("%f", &salary);
    }
    void printRecord()
    {
        printf("Name : %s\n", name);
        printf("Empid : %d\n", empid);
        printf("Salary : %.2f\n",salary);
    }
};

int main()
{
    struct Employee emp;
    // struct Employee  : Data-type
    // emp : variable / object
    
    emp.acceptRecord();
    //emp.salary = 0.0f;// NA 
    emp.printRecord(); 

    return 0;
}