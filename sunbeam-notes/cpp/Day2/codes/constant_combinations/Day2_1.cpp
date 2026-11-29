#include<stdio.h>
int main()
{
    int b = 20;
    const int *ptr = &b; 
    //b = 30; 
    //*ptr = 30; 
    return 0;
}

int main4()
{
    const int a = 10; 
    const int * const ptr = &a; 
    printf("a : %d\n",a); //10 // OK 
    printf("*ptr : %d\n",*ptr); // 10 -- OK 
    //*ptr = 30; // NOT OK 
    const int b = 20; 
    //ptr =&b; // NOT OK 
    return 0;
}

int main3()
{
    int a = 10; 
    int b = 20; 
    int * const ptr = &a;
//ptr is a constant pointer pointing to non-constant int variable  
    printf("a : %d",a); //10 // OK 
    printf("*ptr : %d",*ptr); // 10 -- OK 
    a = 20; // OK 
    printf("a : %d",a);// 20
    //ptr = &b; // NOT OK  
    return 0;
}

int main2()
{
    // const int a = 10; 
    // //const int const *ptr = &a; 
    // printf("a : %d\n",a); //10 
    // //printf("a : %d\n",*ptr); // 10 
    // //*ptr = 20; // NOT OK 
    // const int b = 20; 
    // ptr = &b; // OK 
    // printf("a : %d\n",*ptr); // 20 
    return 0;
}
 
int main1()
{
    const int a = 10;  //needs a init 
    // we cannot init constant variable on separate line 
    printf("a : %d",a); //10 --> OK 
    //a = 20; // NOT OK  
    
    return 0;
}
