#include<iostream>
using namespace std;
//Inheritance:-The capability of a class to derive properties and characteristics from another class is 
// called Inheritance.
//parent class
class Person
{

   // private:
    protected://access specifier :- it will allow to access the member of class within same class as well as within 
    //same heirarchy (in deribved class)
    //properties of base class Person
        string name;
        int age;
        string add;
    public:
        Person()
        {
            name="OM";
            age=23;
            add="Pune";
            cout<<"Inside the Person class constructor"<<endl;
        }
        //member function of parent class Person
        void display()
        {
            cout<<"name="<<name<<endl;
            cout<<"age="<<age<<endl;
            cout<<"Add="<<add<<endl;
        }

        ~Person()
        {
            cout<<"Inside the destructor of Person class"<<endl;
        }
};

//derived class
class Employee: private Person//here public is mode of inheritance// exending the derived class Employee from it's base class Person 
{
    private: //access specifier
        int id;
        string dept;
        double sal;
    public://access specifier
        Employee()
        {
            id=101;
            dept="DAC";
            sal=5000;
            cout<<"In side the Employee class constructor"<<endl;

        }
        //member funtion of derived class
        void print()
        {
            cout<<"name="<<name<<endl; // asseccing the base class properties in devired class
            cout<<"age="<<age<<endl;
            cout<<"add="<<add<<endl;
            cout<<"Id="<<id<<endl;
            cout<<"Dept="<<dept<<endl;
            cout<<"Sal="<<sal<<endl; 
        }

        ~Employee()
        {
            cout<<"Inside the destructor of Employee class"<<endl;
        }
};


int main()
{
    Employee e1; // e1 is an object of derived class
    //Note:- base class constructor will get called first afetr that derived class constructor 
    //will be called

    //Note:- Destructor calling sequence is exactly opposit  of constructor calling sequence 
    // that is destructor of derived calss will get called 1st and at last destructor of parent class will
    // be called.

    e1.print();
    //e1.name;//Not ok // you can not access the potected members of class outside the class or hierarchy
}