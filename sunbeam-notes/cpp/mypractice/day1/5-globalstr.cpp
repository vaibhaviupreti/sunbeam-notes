#include <stdio.h>
#include <typeinfo>
struct Employee
{
    char name[20]; // 20 bytes
    int empid;     // 4
    float salary;  // 4
};

void acceptDetails(struct Employee *emp)
{
    printf("............enter name,id,salary.........\n");
    scanf("%s", &emp->name);
    scanf("%d", &emp->empid);
    scanf("%f", &emp->salary);
};

void printDetails(struct Employee *emp)
{
    printf("....................\n");
    printf("All details : %s %d %f\n", emp->name, emp->empid, emp->salary);
    printf("Name : %s\n", (*emp).name);
    printf("Nametype : %s\n", typeid((*emp).salary).name());
}

int main()
{
    struct Employee emp;
    printf("\nEmployee Details:\n");
    acceptDetails(&emp);
    printDetails(&emp);
}