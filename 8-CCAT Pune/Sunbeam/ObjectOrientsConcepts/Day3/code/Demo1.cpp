#include<iostream>
using namespace std;
//class : - blue print for an obj of class
class Person
{
    //default access specifier of class is private
    private:
        //data members of class
        string name;
        int age;
        string add;
    public:
    //member function of class
    void Walk()
    {

        cout<<"Person is walking...!"<<endl;
    }
        //member function of class
    void Talk()
    {
        cout<<"person is talking"<<endl;
    }
        //member function of class
    void Eat()
    {
        cout<<"Person is eating"<<endl;
    }
     //member function of class
    void accept()
    {
        cout<<"Enter the name="<<endl;
        cin>>name;
        cout<<"Enter the age="<<endl;
        cin>>age;
        cout<<"Enter the add="<<endl;
        cin>>add;
    }
     //member function of class
    void display()
    {
        cout<<"Name="<<name<<endl;
        cout<<"Age="<<age<<endl;
        cout<<"Add="<<add<<endl;
    }
};//end of class


int main()
{
    
    Person p1; // p1 is an obj of class Person(p1 obj of class will get the memory in stack section)

    //how to access the member functin of class
    p1.accept();//calling the member function of class
    p1.display();//calling the member function of class
    p1.Walk();//calling the member function of class
    p1.Talk();//calling the member function of class
    p1.Eat();//calling the member function of class
}