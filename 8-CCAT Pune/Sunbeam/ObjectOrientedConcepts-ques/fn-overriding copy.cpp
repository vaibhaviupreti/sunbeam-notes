#include<iostream>
using namespace std;

class Person{
    protected: 
        string name;
        string add;
        int age;
    public:
        Person(){            
            name:"Om";
            add:"Pune";
            age:52;
            cout<<"Constructor:Person"<<endl;
        }
        
        void display(){
            cout<<"name: "<<name<<endl;
            cout<<"age: "<<age<<endl;
            cout<<"add: "<<add<<endl;
        }

        ~Person(){
            cout<<"Destructor:Person"<<endl;
        }
};

class Employee:public Person 
{
    private:
        int id;
        string deptt;
        double salary;
    public:
        Employee(){
            id=1;
            deptt:"DAC";
            salary:5000.00;
            cout<<"Constructor:Employee"<<endl;
        }

        void display(){
            cout<<"ID: "<<id<<endl;
            cout<<"Department: "<<deptt<<endl;
            cout<<"Salary: "<<salary<<endl;
        }

    ~Employee(){
        cout<<"Destructor:employee"<<endl;
    }

};

int main(){

    // base class obj
    Person p1;
    p1.display();

    // 
    Employee e1;
    e1.display();

    // storing add of derived class obj inside base class ptr var.
    Person *p1=&e1;
    
    return 0;
}
