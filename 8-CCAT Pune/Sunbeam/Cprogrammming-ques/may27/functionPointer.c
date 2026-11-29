#include <stdio.h>
int sum(int a,int b){
    int result=a+b;
}
int main(){
    printf("outputs are as follows...");
    // printing function's address by name and by its address
    printf("\n\nhello function add fn name.. %u",sum);
    printf("\nhello function add by &.. %u",&sum);

    // storing function's address with the help of pointer or
    int (* fptr)(int a, int b)=sum; //stores address of function
    //DT   ptr     params      fn_name

    printf("\n\nfn ptr value %d ",fptr); //prints address of function
    int res=fptr(10,20);
    printf("\nresult of 10+20 is: %d",res); //30

    printf("\n\n");
}