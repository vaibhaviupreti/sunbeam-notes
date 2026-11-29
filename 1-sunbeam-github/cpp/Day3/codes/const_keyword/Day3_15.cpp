#include<iostream> 
using namespace std; 
//ctor cannot be const 
//we cannot declare global function const , class cannot const 
//local pointer and global pointer can be made const 
//data-member can be const 
//member funtion  can be const 
class Test 
{
    private: 
    int num1; 
    int num2;
    
    public: 
    Test(void ) : num1(0) , num2(0)
    {   }
    //Test * const this = &t1 
    void showRecord( void ) 
    {
        cout<<"num1 : "<<num1<<endl; 
        cout<<"num2 : "<<num2<<endl; 
    }
    // const Test * const this = &t1 
    void printRecord( void ) const 
    {   
        cout<<"num1 : "<<num1<<endl; 
        cout<<"num2 : "<<num2<<endl; 
    }
    
}; 
int main()
{
    //const Test t1;
    //t1.printRecord( ); // OK 
    //t1.showRecord( ); // NOT OK  
    
    Test t2; 
    t2.printRecord( ); // OK 
    t2.showRecord( ); // OK 
    return 0;
}
