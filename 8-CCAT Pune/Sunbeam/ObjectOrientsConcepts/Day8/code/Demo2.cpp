#include<iostream>
using namespace std;
// exception handling
//run time error is called as eception  
//in C++ Exception handling can be implemented using try...catch and throw
int  main()
{
    try{
        // Code which may possibly generate the exception
        cout<<"Hello Sunbeam Pune...!"<<endl;
        cout<<"Hello Sunbeam Karad...!"<<endl;
        throw 'A'; //throwing an exeception
        cout<<"Hello Sunbeam Kolhapur...!"<<endl; // never be executred
        cout<<"code to release the printer"<<endl;// never be executred
        cout<<"code to release the file sys"<<endl;// never be executred
        cout<<"code to release the memory"<<endl;// never be executred

    }
    catch(int ex)
    {
        //handling the exception
        cout<<"catch(int ex) error code="<<ex<<endl;
        cout<<"code to release the printer"<<endl;
        cout<<"code to release the file sys"<<endl;
        cout<<"code to release the memory"<<endl;
    }
    catch(double ex)
    {
         //handling the exception
         cout<<"catch(double ex) error code="<<ex<<endl;
         cout<<"code to release the printer"<<endl;
         cout<<"code to release the file sys"<<endl;
         cout<<"code to release the memory"<<endl;
    }
    catch(...)//generic or default catch block:- to handle the unknown exexcption it is used
    {
         //handling the exception
         cout<<"We are in generic or default catch block"<<endl;
         cout<<"code to release the printer"<<endl;
         cout<<"code to release the file sys"<<endl;
         cout<<"code to release the memory"<<endl;
    }
   
}