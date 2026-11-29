#include<iostream> 

using namespace std; 
class ArithmeticException
{
    private: 
    string message; 
    public: 
    ArithmeticException( string message)
    {
        this->message = message; 
    }
    string getMessage( void )
    {
        return this->message; 
    }
}; 
void acceptRecord(string msg , int &number)
{
    cout<<msg; 
    cin>>number; 
}
void printRecord(int res) 
{
    cout<<"res : "<<res<<endl; 
}
//detect the problem and throw the problem 
//to maintain docs , because implementer and caller can be different 
//Exception specification list   
int calculate(int num , int den) throw(ArithmeticException)
{
    if(den == 0)
     throw ArithmeticException("Divide by zero"); 
    return num / den; 
}
int main()
{
    cout<<"Resource opened"<<endl; 
    int num1; 
    acceptRecord("num1 : ",num1);
    
    int num2; 
    acceptRecord("num2 : ",num2); 

    try
    {
         int res = calculate(num1,num2); 
         printRecord(res);    
    }
    catch(ArithmeticException ex)
    {
        cout<<ex.getMessage()<<endl; 
    }
    
    cout<<"Resource close"<<endl;
    return 0;
}
