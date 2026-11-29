#include <stdio.h>
#include <string.h>
int main()
{

    struct Employee
    {
        // structure members
        char name[20]; // 20 bytes
        int empid;     // 4
        float salary;  // 4
    };
    struct Employee emp;
    // struct Employee  : Data-type
    // emp : variable / object

    // emp.name = "Ketan";

    strcpy(emp.name, "Ketan");
    emp.empid = 1;
    emp.salary = 1000.00;

    printf("Name : %s\n", emp.name);
    printf("Empid : %d\n", emp.empid);
    printf("Salary : %.2f\n", emp.salary);
    return 0;
}
int main3()
{

    struct Employee
    {
        // structure members
        char name[20]; // 20 bytes
        int empid;     // 4
        float salary;  // 4
    };
    struct Employee emp = {"Ketan", 1, 1000.00};
    // struct Employee  : Data-type
    // emp : variable / object

    printf("Name : %s\n", emp.name);
    printf("Empid : %d\n", emp.empid);
    printf("Salary : %.2f\n", emp.salary);
    return 0;
}
int main2()
{

    struct Employee
    {
        // structure members
        char name[20]; // 20 bytes
        int empid;     // 4
        float salary;  // 4
    };
    struct Employee emp;
    // struct Employee  : Data-type
    // emp : variable / object
    printf("Name : ");
    scanf("%s", emp.name);

    printf("Empid : ");
    scanf("%d", &emp.empid);

    printf("Salary : ");
    scanf("%f", &emp.salary);

    printf("Name : %s\n", emp.name);
    printf("Empid : %d\n", emp.empid);
    printf("Salary : %.2f\n", emp.salary);
    return 0;
}

int main1()
{
    char name[20];
    int empid;
    float salary;

    printf("Name : ");
    scanf("%s", name);

    printf("Empid : ");
    scanf("%d", &empid);

    printf("Salary : ");
    scanf("%f", &salary);

    printf("Name : %s\n", name);
    printf("Empid : %d\n", empid);
    printf("Salary : %.2f\n", salary);
    return 0;
}
