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
        
        virtual void display(){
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

    Employee e1;
    
    Person *ptr=&e1;
    ptr->display(); // here derived version Diaplay will get called
    // display fn is virtual in base class
    // called at runtime
    // will come to know which obj func is called(add stored in base class obj ptr)
    
    return 0;
}
