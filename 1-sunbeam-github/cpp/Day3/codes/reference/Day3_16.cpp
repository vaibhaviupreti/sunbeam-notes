#include<iostream> 
//typedef is used to create the alias for existing data type (class / structure)
//reference is used to create alias of existing object
using namespace std; 
void swap(int &n1 , int &n2)
{
    int temp = n1; 
    n1 = n2; 
    n2 = temp; 
}
int main()
{
    int a = 10 , b = 20; 
    swap(a,b); 
    cout<<"a : "<<a<<endl; 
    cout<<"b : "<<b; 
    return 0;
}

int main6()
{
    int num1 = 10; 
    int num2 = 20; 
    int &num3 = num1; 
    num3 = num2; 
    cout<<num1<<endl; 
    cout<<num2<<endl; 
    cout<<num3<<endl; 
    return 0;
}

int main5()
{
    int num1 = 10; // referent 
    int &num2 = num1; // reference
    int &num3 = num2;  // reference  
    ++num1; 
    ++num2; 
    ++num3; 
    
    cout<<&num1<<endl; //13
    cout<<&num2<<endl; //13
    cout<<&num3<<endl; //13  
    return 0;
}
int main4()
{
    int num1 = 10; // referent 
    int &num2 = num1; // reference
    int &num3 = num1;  // reference  
    ++num1; 
    ++num2; 
    ++num3; 
    
    cout<<num1<<endl; //13
    cout<<num2<<endl; //13
    cout<<num3<<endl; //13  
    return 0;
}
int main3()
{
    int num1 = 10; // referent 
    int &num2 = num1; // reference 
    ++num1; 
    ++num2; 
    
    cout<<num1<<endl; //12
    cout<<num2<<endl; //12  
    return 0;
}

int main2()
{
    int num1 = 10; // referent 
    int &num2 = num1; // reference 
    //cout<<&num1<<endl; 
    //cout<<&num2<<endl; 
    
    cout<<num1<<endl; //10 
    cout<<num2<<endl; //10  
    return 0;
}

int main1()
{
    int num1 = 10; 
    int num2 = num1; 
    cout<<"num1 : "<<num1<<endl; 
    cout<<"num2 : "<<num2<<endl; 
    return 0;
}
