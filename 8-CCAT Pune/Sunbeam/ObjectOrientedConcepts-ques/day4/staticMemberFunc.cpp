//Topic: static member function:

#include <iostream>
using namespace std;

class Test{
    private:
        // initializing data members:why in private?
        static int count; //static data member
        int temp; //non-static data member
        const float pi; //constant member function:init here or in constructor definition
   
    public:
        // constructor
        Test():temp(20),pi(3.14) // constructor members init list
        {
            cout<<"Inside constructor of class."<<endl;
            // ___data member of class(static:globally and constant:const init list )
            // count=1; //NOT ok | static:no meaning here//globally declared
            // pi=0;//NOT ok | constant: value is not modifiable, init in "const member init list"
            // temp=10; //non static: OK | this value is preferred over, constructor members init list
        }

        // static member function
        static void display(){
            //accessing
            // ___data member of class.(only static data mem inside static are OK).......
            cout<<"Static member function[print count] = "<<count<<endl;//static: OK
            // cout<<"Static member function[print pi] = "<<pi<<endl;//non static: NOT ok
            // cout<<"Static member function[print temp] = "<<temp<<endl<<endl;//non static: NOT ok

            // modifying
            cout<<"Static member function[modified count] = "<<++count<<endl;//
            // cout<<"Static member function[modified pi] = "<<++pi<<endl;//NOT ok: const-non modiable
            // cout<<"Static member function[modified temp] = "<<++temp<<endl;//NOT ok
        }

        // non static member function
        int print(){
            // accessing
            // ___data member of class.(only static data mem inside static are OK).......
            cout<<endl;
            cout<<"non static member function[print count] = "<<count<<endl;//
            cout<<"non static member function[print pi] = "<<pi<<endl;//
            cout<<"non static member function[print temp] = "<<temp<<endl<<endl;//

            // modifying
            cout<<"non static member function[modified count] = "<<++count<<endl;//
            // cout<<"non static member function[modified pi] = "<<++pi<<endl;//NOT ok: const-non modiable
            cout<<"non static member function[modified temp] = "<<++temp<<endl;//


            return 0;
        }

        ~ Test(){
            cout<<"Inside destructor"<<endl;
        }
}; //end of the class*

int Test::count = 0;

int main(){
    // std::cout<<"Hello"<<std::endl;
    // cout<<"Hello"<<endl;

    // objects of Test class 
    Test t1,t2,t3; //constructor will get called 3 times.
    
    // Test t1; //check for 1 and check for all for the updated value
    t1.print();
    t1.display();
    
    t2.print();
    t2.display();
    
    t3.print();
    t3.display();
    
    Test::display();//calling static member function without object//with class name 
}