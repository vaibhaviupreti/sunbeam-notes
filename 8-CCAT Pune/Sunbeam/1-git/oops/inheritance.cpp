#include<iostream>
using namespace std;

class Person{
    // data mem.........
    protected: //private : def
        string name;
        string add;
        int age;
    // mem fn...............
    public:
        Person(){            
            name:"Om";
            add:"Pune";
            age:52;
            cout<<"Constructor:Person"<<endl;
        }
        
        // mem fn
        void display(){
            cout<<name<<endl;
        }

        ~Person(){
            cout<<"Destructor:Person"<<endl;
        }
};

// establishing inheritance
class Employee:public Person //extending derived /child class emp from its base class Person
{
    private:
        int id;
        string deptt;
        double salary;
    public:
    Employee(){
        id=1;
        deptt:"DAC";
        salary:5000;
        cout<<"Constructor:employee"<<endl;
    }
    void Print(){

        cout<<"INSIDE PRINT FUNCTION "<<endl;
        // BASE CLASS DATA MEMBER
        cout<<"Age(base class): "<<age<<endl; //member "Person::age" (declared at line 8) is inaccessible | provide access specifier: protected
        
        cout<<"ID: "<<id<<endl;
        cout<<"deptt: "<<deptt<<endl;
        cout<<"salary: "<<salary<<endl;
    }
    ~Employee(){
        cout<<"Destructor:employee"<<endl;
    }

};

int main(){
    cout<<"main";

    Employee e1;
    // process: 
    //mem alloc->constructor
    // here person class const will called first
    //control will come back to employee class
    //control will come to main
    //destructor will be called: first derived, then base/Person class 
    
    cout<<""<<endl;

    e1.Print();
    // e1.name(); //because it has protected access specifier 
    // access is allowed only with in same hierarchy

    cout<<""<<endl;
    
    return 0;
}
