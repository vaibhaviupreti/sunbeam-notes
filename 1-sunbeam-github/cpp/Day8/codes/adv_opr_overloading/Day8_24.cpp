#include<iostream>

#define size 3 
using namespace std; 
class ArrayIndexOutOfBoundException
{
    private: 
    string message; 
    public: 
    ArrayIndexOutOfBoundException(string message)
    {
        this->message = message; 
    }
    string getMessage( void )
    {
        return this->message; 
    }
}; 
class Array 
{   
    private: 
    int arr[size]; 
    public: 
    Array( void )
    {
        arr[0] = 10; 
        arr[1] = 20; 
        arr[2] = 30; 
    }
    int& operator[]( int index)
    {
        if(index >= 0 && index < size)
           return arr[index]; 
        else 
          throw ArrayIndexOutOfBoundException("Invalid index"); 
    }
}; 
int main()
{
    Array a1; 
    //int element  = a1[0];//a1.operator[]( 0 ); 
    a1[1] = 200; //a1.operator[](1) 
    int ele = a1[1]; 
    cout<<ele<<endl; 
    return 0;
}
