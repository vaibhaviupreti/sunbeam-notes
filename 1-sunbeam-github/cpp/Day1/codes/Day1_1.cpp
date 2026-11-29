#include<stdio.h> 

//main is a user-defined function 
//main task of main function is to call other functions 
//per-project we can write only one main function 
//main is called as entry-point function 
//if we dont write main function and try to compile it will give linker error 
//we cannot declare main as const , static 
//we cannot define main function inside the class / structure / union 
// main should be global function 
void print( void ); // global function declaration 
int main()
{
    //void print( void ); // local function declaration 
    print( ); 
    return 0;
}
void print( void ) // function defination 
{
    printf("Hello world"); 
}
