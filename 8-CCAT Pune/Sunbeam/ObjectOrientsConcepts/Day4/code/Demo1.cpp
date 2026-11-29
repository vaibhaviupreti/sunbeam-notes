#include<iostream>
using namespace std;

class Test
{
    private:
        static int count;
        int temp; //non static data member
    public:
        Test()
        {
            temp=10; //init the non static data member
            cout<<"Inside the constructoir of class."<<endl;

        }
        
        void print()
        {
            cout<<"count="<<++count<<endl;//10+1=>11+1=>12 + 1=> 13
            cout<<"tempt="<<++temp<<endl;//11+1=>11 // 10+1=>11 //10+1=>11
        }
    };
 
    int Test::count = 10; //init or definition of static data member
    
int main()
{

    Test t1,t2,t3; //object of test class
    t1.print();
    t2.print();
    t3.print();

}