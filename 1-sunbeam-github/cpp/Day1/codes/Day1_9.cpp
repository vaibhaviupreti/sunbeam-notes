#include <stdio.h>
#include <string.h>
// Global structure
int x; // global variable 
class Employee
{
    
    //data member / fields / properties / attributes 
    private: 
    char name[20]; // 20 bytes
    int empid;     // 4
    float salary;  // 4
    public:
    //member functions / methods / behaviour / operation  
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
    Employee emp;
    int z; 
    // struct Employee  : Data-type
    // emp : variable / object
    
    //emp.acceptRecord();
    emp.Employee::acceptRecord( ); //message passing  
    //emp.salary = 0.0f; // NA 
    //emp.printRecord();    
    emp.Employee::printRecord( ); //message passing 

    return 0;
}