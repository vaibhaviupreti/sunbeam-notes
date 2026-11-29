#include<iostream>
using namespace std;
//allocating dynamic memory for array or block
int main()
{

    double * ptr= new double[5];//5 * 8=40 byte dynamic memory will be allocatged in heap section
    //init with garbage and address will be returned

    for(int i=0;i<5;i++)
    {
        cout<<"arr ele="<<ptr[i]<<endl;
    }
    ptr[0]=11.22;
    ptr[1]=22.11;
    ptr[2]=33.22;
    ptr[3]=44.22;
    ptr[4]=55.22;
    cout<<"Array elements after modification"<<endl;

    for(int i=0;i<5;i++)
    {
        cout<<"arr ele="<<ptr[i]<<endl;
    }

    //Q. how to deallocated the memory for dynamic block ?
    // => delete [] pointer_variable; 
    delete [] ptr;//dynamic block memory will be deallocated.
    // ptr=> holding the base address of deallocated memory which is dangling poiner
    ptr=NULL;//to avoid the dandling pointer

}