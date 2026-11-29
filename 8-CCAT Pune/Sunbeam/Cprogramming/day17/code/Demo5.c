#include<stdio.h>
// 1. declaration or forward declaration or prototy declaration
void hi();


// compilation of c Program is top to bottum

//approach we follow in POP (C programming)=>
//In POP to provide the solution for problem statement we write function, 
//function is basic bulding block of POP
//1.Dvelop the calc? 
//2.slipt problem stmt in to small problem stmt
//Add?

// Sub?

// Mul?

// Div?

// Mod?

//3. Provide the solution for small problem statement

void add(int n1,int n2)
{
    printf("\n add=%d",n1+n2);
}


void Sub(int n1,int n2)
{
    printf("\n Sub=%d",n1-n2);
}


void Mul(int n1,int n2)
{
    printf("\n Mul=%d",n1*n2);
}


void add(int n1,int n2)
{
    printf("\n Div=%d",n1/n2);
}


void Mod(int n1,int n2)
{
    printf("\n Mod=%d",n1%n2);
}




int main()
{
    //c program execution flow => as soon as I run the C program controll run the main() and
    // instrction/statements in main() will execute top to bottum 
    //3.function call
    hi();//error or warning
    add(10,20);
    Sub(20,5);
    mul(11,22);
}

//2. definition
void hi()
{
    printf("\n Hi Students...!");
}