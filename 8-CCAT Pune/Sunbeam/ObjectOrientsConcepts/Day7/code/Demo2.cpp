#include<iostream>
using namespace std;
//solution to diamond problem => virtual base class
//indirect base class of class D
class A
{

    public:
        A()
        {
            cout<<"Inside the class A constructor...!"<<endl;
        }

        ~A()
        {
            cout<<"Inseide the class A desrtuctor...!"<<endl;
        }
};

//derved class of class A
class B: virtual public A //virtual base class
{

    public:
        B()
        {
            cout<<"Inside the class B constructor...!"<<endl;
        }

        ~B()
        {
            cout<<"Inseide the class B desrtuctor...!"<<endl;
        }
};

//derived class of class A
class C: virtual public A //virtual base class
{

    public:
        C()
        {
            cout<<"Inside the class C constructor...!"<<endl;
        }

        ~C()
        {
            cout<<"Inseide the class C desrtuctor...!"<<endl;
        }
};

//class D is derived class of class B and class C
//indirect derived class base class A
class D:public B, public C
{

    public:
        D()
        {
            cout<<"Inside the class D constructor...!"<<endl;
        }

        ~D()
        {
            cout<<"Inseide the class D desrtuctor...!"<<endl;
        }
};


int main()
{
    D d1; // obj of indirect derived class D

}