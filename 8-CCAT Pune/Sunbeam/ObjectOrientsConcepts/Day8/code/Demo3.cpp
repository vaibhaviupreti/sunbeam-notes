#include<iostream>
using namespace std;
//RTTI(Run Time Type Information)
int main()
{
    float num1;
    
    //Q. During my program is excuting I want to know the data type of num1?
    

    const type_info & type= typeid(num1);
    string type_name=type.name();//return the data type of object we passed to typeid()
    cout<<"data type of num1="<<type_name<<endl;


}