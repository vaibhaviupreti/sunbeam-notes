// 1> Write a .c file having a employee struct contains
// empID,empName,empSalary,and two function AcceptData and 
// printEmpData . and call these function in main()

#include <stdio.h>
typedef struct Employee
{
    int empID;
    char empName[50];
    int empSalary;
}emp;
// void AcceptData(emp * employee);

void AcceptData(emp * employee){
    printf("\nEnter Employee ID: ");
    scanf("%d",&employee->empID);

    getchar();
    // "%s" skips the newline (as %s ignores leading whitespace) and waits for non-whitespace input, but &employee->empName is incorrect, risking memory issues.

    printf("\nEnter Employee Name: ");
    scanf("%s",&employee->empName);

    printf("\nEnter Employee Salary: ");
    scanf("%d",&employee->empSalary);
}

int printEmpData(emp * employee){
    printf("\n\nemployee ID: %d",employee->empID);
    printf("\nemployee Name: %s",employee->empName);
    printf("\nemployee Salary: %d",employee->empSalary);
}


int main(){
    //created an instance for structure emp
    emp employee1;

    // called fn with address passed in agrs
    AcceptData(&employee1); 
    printEmpData(&employee1);
    return 0;
}

// tougher version: try with multiple inputs