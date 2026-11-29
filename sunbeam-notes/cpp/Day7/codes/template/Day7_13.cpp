#include<iostream> 

using namespace std; 
template<typename T>
class Array
{
    private: 
    T *arr; 
    int size; 
    public: 
    Array( int size = 0 )
    {
        if(size > 0)
        {
            this->size = size; 
            this->arr = new T[this->size]; 
        }
        else 
          cout<<"NULL"; 
    }
    void acceptRecord( void )
    {
        for(int index = 0 ; index < this->size ; index++)
        {
            cout<<"Element : "; 
            cin>>arr[index]; 
        }
    }
    void printRecord( void )
    {
        for(int index = 0 ; index < this->size ; index++)
        {
            cout<<"Element : "<<arr[index]<<endl; 
        }
    }
    ~Array( )
    {
        if(this->arr!=NULL)
        {
            delete[] arr; 
            this->arr = NULL; 
        }
    }
}; 

int main()
{
    Array<int> a1(3);
    a1.acceptRecord( );
    a1.printRecord( );   
    return 0;
}
