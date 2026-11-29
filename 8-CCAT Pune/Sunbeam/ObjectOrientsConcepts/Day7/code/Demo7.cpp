#include<iostream>
using namespace std;
//interface :- in c++ there is no key word as interface but there is concept of interface 
class Calc  //interface
{
    public:
    virtual void add(int num1, int num2)=0;// pure virtual function
    virtual void sub(int num1, int num2)=0;// pure virtual function
    virtual void div(int num1, int num2)=0;// pure virtual function
    virtual void mul(int num1, int num2)=0;// pure virtual function
};


//implementing the interface
class CalcImpl: public Calc
{
    public:
    //overriding the pure virtual function
     void add(int num1, int num2)
    {
        cout<<"res="<<num1+num2<<endl;
    }
     void sub(int num1, int num2)
    {
        cout<<"res="<<num1-num2<<endl;
    }
     void div(int num1, int num2){
        cout<<"res="<<num1/num2<<endl;
    }
     void mul(int num1, int num2){
        cout<<"res="<<num1*num2<<endl;
    }

};

int main()
{
    CalcImpl cal;
    Calc * cptr=&cal;
    cptr->add(10,20);
    cptr->sub(40,20);
    cptr->div(100,20);
    cptr->mul(11,22);
}