#include <stdio.h>

int main(){
    // var declaration...................
    // int a; //declaration
    // a=40; //initialized-we can assign value later
    // a=50; //can reassign too
    // printf("a is %d",a);

    // read-only variable.................
    // const int MAX=100;
    // const int MIN; //can be initialized here only
    // MIN=200; //error: assignment of read-only variable 'MIN'
    // MAX=1000; //error: assignment of read-only variable 'MAX'
    // printf("MAX value is %d",MAX);
    // printf("MAX value is %d",MIN);

    // #define SIZE=100;
    // SIZE=200; //not possible

    // format specifiers.................
    // float per=96.789888;
    // double num=96.789888;
    // printf("%d",per); //96
    // printf("%c",per); //` grave accent:for 96
    // printf("\n%f",per); //96.789886: less precision 6-7 digits
    // float per is automatically promoted to double when passed to printf, as printf uses variable arguments and float is converted to double per C's default argument promotion rules.
    // printf("\n%lf",num); //96.789888: higher precision, 15-16 digits
    // printf("\n %.2lf",per); //96.789001 


    // SIZEOF operator................
    // int x=45;
    // char ch1='A'; //can only hold one char
    // char ch2[] = "Apple"; // Array to hold string
    // or
    // char *ch2 = "Apple"; // Pointer to string literal
    
    // int store=sizeof(200);
    // printf("\n%d",sizeof(200)); 

    // printf("\nsize of a %d",sizeof("A")); //arr of strings
    // printf("\nsize of A %d",sizeof('A')); //character constant:taken as int[b/c ASCII value (numerical)]
    // printf("\nsize of ch1 %d",sizeof(ch1)); //char variable[size of char 'A']

    // printf("%d",sizeof(100+12.3)); //return size of largest operand..double 12.3

    // prinf.................
    
    // int institute = printf("SUNBEAM"); //7 gets stored   
    // SUNBEAM has 7 char
    // int institute = printf("\n","SUNBEAM"); //note:if \n then 8 will get stored
    // printf("\n%d",institute); //7
    
    // int remainder=3;
    // int store_r = printf("%d",remainder); //terminal:"3"
    // printf("\n%d",store_r); //has 1

    // printf("\nHELLO\tWORLD");
    // printf("\nHELLO\rME!");
    
    // printf("result is %d",'\r'-'\b'); //expression will take ASCII of char inside '' & 13-8=5
     



    
    

}