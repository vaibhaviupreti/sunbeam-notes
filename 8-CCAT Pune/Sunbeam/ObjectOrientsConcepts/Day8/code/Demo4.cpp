#include<iostream>
using namespace std;

//template
//generic function
template<typename T>// T is variable for data type
T sum(T num1,T  num2) //int sum (int num1 ,int num2) //double sum(double num1, double num2) 
{
    return num1+num2; //10+20=>30
}
int main()
{
    int result1;
    result1 = sum<int> (10,20);  //calling the generic function while this we have passed data type of data(argument)

    cout<<"sresult1="<<result1<<endl;

    double result2;
    result2= sum<double>(11.22,33.44);//calling the generic function while this we have passed data type of data(argument)
           //nameOfFunction<dataTypeOfData> (argument)
    cout<<"sresult2="<<result2<<endl;      
}

// double sum(double num1,double num2)
// {
//     return num1+num2;
// }

// float sum(float num1,float num2)
// {
//     return num1+num2;
// }


// int sum(int num1,int num2)
// {
//     return num1+num2;
// }




