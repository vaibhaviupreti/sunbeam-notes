#include <stdio.h>
#include <string.h>

int main()
{
    struct Employee
    {
        char name[20];
        int empid;
        int salary;
    };

    struct Employee emp = {"Alice", 101, 50000};

    printf("Name: %s\n", emp.name);
    printf("EmpID: %d\n", emp.empid);
    printf("Salary: %d\n", emp.salary);

    return 0;
}