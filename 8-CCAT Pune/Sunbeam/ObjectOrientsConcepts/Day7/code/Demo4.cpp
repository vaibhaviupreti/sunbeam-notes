#include<iostream>
using namespace std;
//early binding => will be resoved at compile time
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
        //choice 2
    Person *p1=&e1;//upcasting here p1 is pointer var of base class Person
    //Storing an address of derived class obj inside the base class pointer variable.
    
    p1->display();//here base class versionof display function will be called
    //as this call will be resolved at compile time and during compile time it is not known 
    //which derived class address p1 is going hold and hence controll would call the display
    //function as per data type of pointer(base class display function will be called)
}