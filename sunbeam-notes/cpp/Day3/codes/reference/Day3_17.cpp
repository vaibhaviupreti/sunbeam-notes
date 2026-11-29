#include<iostream> 
using namespace std; 
class A 
{   
    public: 
    int a1; 
    int a2; 
    int a3; 
    A( void )  : a1(0) , a2(0) , a3(0)
    {   }
}; 

class Test 
{
    private: 
    char &ref; 
    public: 
    Test(char &ch) : ref(ch)
    {   }
    void incr( void )
    {
        ref++; 
    }
    void display( void )
    {
        cout<<"char : "<<ref<<endl; 
    }
}; 

void input(A &obj1)
{
    cout<<"Enter the values :"; 
    cin>>obj1.a1>>obj1.a2>>obj1.a3; 
}
void display(A &obj1)
{
    cout<<obj1.a1<<obj1.a2<<obj1.a3<<endl; 
}

int main()
{
    //char ch = 'A'; 
    //char &ch1 = ch; 
    //cout<<sizeof(ch1);
    //cout<<sizeof(Test)<<endl;  
    // Test t1(ch); 
    // t1.incr( ); 
    // t1.display( ); 
    
    // A obj1; 
    // ::input(obj1); 
    // ::display(obj1); 

    char ch1 = 'A' , ch2 = 'B' , ch3 = 'C'; 
    //char& arr[3] = {ch1 , ch2 , ch3}; 

    Test arr[3] = {ch1 , ch2 , ch3}; 
    for(int index = 0; index < 3 ; index++)
        arr[index].incr( ); 
    for(int index = 0; index < 3 ; index++)
        arr[index].display( ); 
    return 0;
}
