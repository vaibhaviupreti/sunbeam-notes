#include<iostream>
using namespace std;
//dynamic memory allocation using new operator
int main()
{
    int * ptr=new int; //allocate the dynamic memory of size 4 byte in
    //to heap section and the memory will be init with garbage value return 
    //an address of dynamic memory 
    cout<<"value at ptr="<<*ptr<<endl;//garbage value
    *ptr=10;//modification
    cout<<"value at ptr after modification="<<*ptr<<endl; //10

    int *pqr=new int(20);//allocate the dynamic memory of size 4 byte in
    //to heap section and the memory will be init with desired value
    //(here => 20) return an address of dynamic memory 
}