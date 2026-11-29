#include<iostream> 
using namespace std; 
class Test 
{
    private: 
    int num1; 
    int num2; 
    public: 
    Test(void ) : num1(0) , num2(0) 
    {   }
    // const Test * const this = &t1 
    void showRecord( void ) const 
    {
        //++this->num1; 
        //++this->num2; 
        //int number = 10; 
        //++number; 
        Test t1; 
        ++t1.num1; 
        cout<<"num1 : "<<num1<<endl; 
        cout<<"num2 : "<<num2<<endl; 
    }
    // const Test * const this = &t1 
    void printRecord( void ) const 
    {
        //++this->num1; 
        //++this->num2;
        cout<<"num1 : "<<num1<<endl; 
        cout<<"num2 : "<<num2<<endl; 
    }
}; 
int main(int argc, char const *argv[])
{
    Test t1;
    t1.showRecord( ); // t1.showRecord(&t1);
    t1.printRecord( ); //t1.printRecord(&t1);   
    return 0;
}
