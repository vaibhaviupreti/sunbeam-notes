#include<iostream>

using namespace std;
//dependency class
class Date
{
    int dd, mm, yy;

    public :
        Date()
        {
            dd=11;
            mm=10;
            yy=2002;
            cout<<"Inside the Date class constructor"<<endl;
        }

        void display()
        {
            cout<<"date="<<dd<<":"<<mm<<":"<<yy<<endl;
        }
        ~Date()
        {
            cout<<"In side the destructor of Date class"<<endl;

        }
    };


    
//dependent
class Person
{
    string name;
    int age;
     Date dob;//Dob is obj
    // Of date class
    // As data member of 
    // Person class
         //DOB   
    public:
        Person()
        {
            age=23;
            name="Om";
            cout<<"Inside the Person class constructor"<<endl;
        }

        void print()
        {
            cout<<"name="<<name<<endl;
            cout<<"age="<<age<<endl;
            cout<<"birth";
            dob.display();
        }
        ~Person()
        {
            cout<<"Inside the Person class Destructor"<<endl;
        }
    };

    int main()
    {
        Person p1;

        p1.print();
    }