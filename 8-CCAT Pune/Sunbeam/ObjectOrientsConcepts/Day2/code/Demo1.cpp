#include<stdio.h>
//namespaces:- to group or organise or dividing the code logically

namespace ns1
{
    //body of namespace
    int num1=30;//element of namespace ns1
    //element of namespace ns1
    void hi()
    {
        printf("\n Hi Students...!");
    }
    //nested name space
    namespace nesNs
    {
        int num1=40; //element of nested namespace
    }
}

namespace ns2
{

    int num1=50;
}

//it the same namecpase as namespace at line no 4
namespace ns1
{
    int num2;
   // int num1;// not ok => compile time error as=> already declared in ns1 above at line no 7
}
int num1=20; // global var
int main()
{
    int num1=10; // local var
    printf("\n num1=%d",num1);//10 => priority will be given to the local var
   // int num1=20;  // name collision  

   //Q. how to access the element of namespace?
   //Ans:- nameofNameSpce::nameOf_Element
   printf("\n num1 of ns1=%d",ns1::num1);//30 //accessing the ele of namespace
    ns1::hi();//accessing the ele of namespace
    printf("\n num1 of nesNs=%d",ns1::nesNs::num1);//accessing the ele of nested namespace
    printf("\n num1 of ns2=%d",ns2::num1);//50//accessing the ele of namespace ns2
    //Q. How to Access the global variable having same name as local variable ?
    //Ans:- ::nameofTheEle
    printf("\n num1 of global namespace=%d" , ::num1); //20 //accessing the ele of global namespace        
}