#include <iostream>
using namespace std;

namespace ntest
{
    class Employee
    {
    private:
        char name[20];
        int empid;
        float salary;

    public:
        //  member function declaration
        void acceptRecord(void);
        void printRecord(void);
    };
}
using namespace ntest; 
// member function defination
void Employee ::acceptRecord(void)
{
    cout << "Name : ";
    cin >> name;
    cout << "Empid : ";
    cin >> empid;
    cout << "Salary : ";
    cin >> salary;
}
void Employee ::printRecord(void)
{
    cout << "Name : " << name << endl;
    cout << "Empid : " << empid << endl;
    cout << "Salary : " << salary << endl;
}
int main()
{
    Employee emp;       // Instantiation
    emp.acceptRecord(); // message passing
    emp.printRecord();  // message passing
    return 0;
}