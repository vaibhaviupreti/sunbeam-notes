#include<iostream>
using namespace std;
//function overriding
//base class
class Person
{

    private:
        string name;
        int age;
        string add;

    public:
        Person()
        {
            name="Om";
            age =23;
            add="Pune";
           // cout<<"Inside the Preson class Constructor"<<endl;
        }
        //member function of person class
        void display()
        {
            cout<<"name="<<name<<endl;
            cout<<"age="<<age<<endl;
            cout<<"add="<<add<<endl;

        }


};

//derived class
class Employee: public Person
{
    private:
        int id;
        string dept;
        double sal;
    public:
        Employee()
        {
            id=101;
            dept="DAC";
            sal=5000;
           // cout<<"Inside the Empklloyee class Caonsrtuctor"<<endl;
        }
        //overriding function
        void display()
        {

            cout<<"id="<<id<<endl;
            cout<<"dept="<<dept<<endl;
            cout<<"sal="<<sal<<endl;
        }
};
int main()
{
    Person p1; //base class obj
   // p1.display(); //base class display function will get called
    Employee e1; // derived class obj
    e1.display(); //
}