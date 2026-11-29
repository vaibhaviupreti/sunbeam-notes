#include<iostream> 

using namespace std; 

int main()
{
    //int *ptr = new int[3]; //12 bytes 
    int *ptr = new int[3](); //default value 0 
    ptr[0] = 10; 
    ptr[1] = 20; 
    ptr[2] = 30; 
    for(int index = 0 ; index < 3 ; index++)
       cout<<ptr[index]<<endl; 
    return 0;
}

int main2()
{
    //int *ptr = new int; // Default value garbage; 
    
    //int *ptr = new int( ); // default value 0 
   
    int *ptr = new int(3);  
    cout<<"Value : "<<*ptr<<endl; 
    return 0;
}

int main1()
{
    //int *ptr = (int*)malloc(sizeof(int)); 
    
    int *ptr = new int; 
    *ptr = 300; 
    cout<<"Value : "<<*ptr;
    delete ptr; // to avoid memory leakage 
    ptr = NULL;  // to avoid dangling pointer 
    
    return 0;
}
