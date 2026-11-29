#include<iostream>
using namespace std;
//Object Slicing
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
        //specific memberd of derived class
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
       
       //specific memberd of derived class
        void print()
        {

            cout<<"id="<<id<<endl;
            cout<<"dept="<<dept<<endl;
            cout<<"sal="<<sal<<endl;
        }
};


int main()
{
    Employee e1; // derived class obj
    Person p1=e1; // object slicing=> assigning the derived class obj into base class obj
    //p1.print(); //not ok as print function is member function of derived class employee and 
    //it is been  sliced out.

    p1.display();//ok as display function is member function of parent class Person which is
    // inherited into derived class obj employee.

    //Person * ptr=new Employee;//OBJ slicing
    // ptr->print();
   // ptr->display();
}