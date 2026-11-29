#include<iostream>
using namespace std;

class Test
{
    private:
        static int count; //static data member
        int temp; //non static data member
    public:
        Test()
        {
            temp=10; //init the non static data member
            cout<<"Inside the constructoir of class."<<endl;

        }
        
        //static member function
        static void display()
        {
            cout<<"count="<<count<<endl;
            // cout<<"temp="<<temp<<endl;//not ok => as temp is non static data memeber
            // print();//not ok => as print is non static memeber member function
            hi(); //ok as hi is another static member function of test class
        }
        //static member function
        static void hi()
        {
            cout<<"Hi Students...!"<<endl;
        }
        //non static member function
        void print()
        {
            cout<<"count="<<++count<<endl;//10+1=>11+1=>12 + 1=> 13
            cout<<"tempt="<<++temp<<endl;//11+1=>11 // 10+1=>11 //10+1=>11
            hi();// you access the static data member as well as static member function 
            //inside the non static member function.
        }
    };
 
    int Test::count = 10; //init or definition of static data member
    
int main()
{

     Test t1,t2,t3; //object of test class
     t1.print();
    // t2.print();
    // t3.print();
    //How to call the static member finction of class?
    // => nameOfClass::nameOfStaticFunction
    Test::display();//calling static member function without obj 
    //with class name
}