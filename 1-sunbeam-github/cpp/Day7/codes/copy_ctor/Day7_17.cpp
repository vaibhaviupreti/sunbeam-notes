#include<iostream> 

using namespace std; 
class Array
{
    private: 
    int *arr; 
    int size; 
    public: 
    Array(int size)
    {
        this->size = size; 
        this->arr = new int[this->size]; 
    }
    //this = &a2
    //other = a1  
    Array(const Array &other)
    {
        //deep copy 
        //step1 : copy the size 
        this->size = other.size; 
        //step2 : allocate the memory for newly created object 
        this->arr = new int[this->size]; 
        //step3 : copy the contents 
        for(int index = 0 ; index < this->size ; index++)
        {
            this->arr[index] = other.arr[index]; 
        }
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
    Array a1(3); 
    Array a2 = a1; 
    a2.printRecord( ); 
    return 0;
}

int main1()
{
    Array a1(3); 
    a1.acceptRecord( ); 
    a1.printRecord( ); 
    return 0;
}
