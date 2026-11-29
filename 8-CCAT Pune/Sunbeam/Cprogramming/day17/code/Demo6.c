#include<stdio.h>
int main()
{

    // compile time error:- syntacticle error
    //printf("\n Hello Students")// ; is missing

    //runtime error:- Prorgram will be compiled successfuly but we will get an error while program is running
    char * ptr="Sunbeam";//RO(read only) data section
    // ptr[1]='o'; //lead to runtime error
    // printf("\n string =%s", ptr);
    
    //Linker error:- When we are linking the .0 or .obj or library of our c program and if some modules are/is missing then
    //in this case linker will throw an error will be called as linker error.
// gcc -c MyMath.c Demo6.c  =>  Demo6.o   // here MyMath.o module is missing which will leads to linker error
//To link the modules => gcc MyMath.o Demo6.o => a.exe

    // Logical error:- Progrm will be get compiled successfully and also will get without any error but we will get unexpected out
    //just because of logical misstake of dev/programmer/user
    // Example
    int arr[5]={10,20,30,40,50};
    //checking the array bound is job of dev/programmer/user but here array bound is wrong which will lead to enxepected output 
    for(int i=0; i<9; i++)
    {
        printf("\n arra ele=%d",arr[i]);
    }
}