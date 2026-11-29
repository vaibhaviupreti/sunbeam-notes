#include<iostream> 

using namespace std; 
#define SIZE 3

class Array 
{
    private: 
    int arr[SIZE]; 
    public: 
    Array( void )
    {
        arr[0] = 10; 
        arr[1] = 20; 
        arr[2] = 30; 
    }
    void printRecord( void)
    {
        for(int index = 0 ; index < 3 ; index++)
            cout<<arr[index]<<endl; 
    }
}; 
int main()
{
    Array a1; 
    a1.printRecord( ); 
    return 0;
}
