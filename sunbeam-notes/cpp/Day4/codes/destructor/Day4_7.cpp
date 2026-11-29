#include<iostream> 

using namespace std; 


class Array 
{
    private: 
    int size; 
    int *arr; 
    public: 
    Array( int size )
    {
        this->size = size; 
        this->arr = new int[this->size]; 
    }
    void acceptRecord( void)
    {
        for(int index = 0 ; index < 3 ; index++)
        {
            cout<<"Element : "; 
            cin>>arr[index]; 
        }
    }
    void printRecord( void)
    {
        for(int index = 0 ; index < 3 ; index++)
            cout<<arr[index]<<endl; 
    }
    ~Array(void)
    {
        
        if(this->arr!=NULL)
        {
            cout<<"~Array(void)"<<endl; 
            delete[] arr; // to avoid memory leakage 
            this->arr = NULL; // to avoid dangling pointer 
        }
    }
}; 
int main()
{
    Array a1(3); 
    a1.acceptRecord( ); 
    a1.printRecord( ); 
    return 0;
}
