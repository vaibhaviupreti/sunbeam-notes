#include<iostream>
using namespace std;
//late binding => declare the base class version of overriding function as virtual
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
        //base class version
        virtual void display()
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
        //derived class version
        void display()
        {

            cout<<"id="<<id<<endl;
            cout<<"dept="<<dept<<endl;
            cout<<"sal="<<sal<<endl;
        }
};
int main()
{
    Employee e1;//e1 is derived class obj
    Person *p1=&e1;//upcasting here p1 is pointer var of base class Person
    //Storing an address of derived class obj inside the base class pointer variable.
    
    p1->display(); // here this fucntion call will be resolved at run time as we have 
    // declared the display funciotn as "virtual" in base class as reasult to this
    //deribed class version of display will be called (whoes obj's address is assigned in 
    //pointer p1)
}