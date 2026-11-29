#include<iostream> 

using namespace std; 

class Person // Base class 
{
    private: 
    string name; // 24  
    int age; // 4 
    public: 
    static int count; 
    Person( void ) : name("") , age(0)
    {   }
    Person(string name , int age ) : name(name) , age(age)
    {   }
    static void fun( )
    {
        //TODO 
    }
    void showRecord( void )
    {
        cout<<"Name : "<<name<<endl; 
        cout<<"Age : "<<age<<endl; 
    }
}; 
int Person :: count = 0; 
class Employee : public Person // Derived class 
{
    private: 
    //string name; //24 
    //int age; // 4 
    int empid; // 4 
    float salary; // 4 
    public: 
    Employee( void ) : empid(0) , salary(0.0)
    {   }
    Employee(string name , int age , int empid , float salary) :empid(empid) , salary(salary)
    {   }
    void displayRecord( )
    {
        // cout<<"Name : "<<name<<endl; 
        // cout<<"Age : "<<age<<endl; 
        cout<<"Empid : "<<empid<<endl; 
        cout<<"Salary : "<<salary<<endl; 
    }
}; 
int main()
{
    Person::fun( ); 
    Employee::fun( );  
    return 0;
}


