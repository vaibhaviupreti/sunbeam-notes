#include<stdio.h>
//Escape sequence:- To format the output of C program
int main()
{

    // printf("Sunbeam Pune");
    // printf("\nSunbeam Karad");
    // printf("\nSunbeam Hinjawadi");
    // printf("\n Sunbeam \t Karad \t Kolhapur \t Satara\n");
    // printf("Sunbeam \rPune");//Puneeam  
    // printf("\v Sunbeam Mrket Yard");
    // printf("\n \a \a");//beep

    printf("Sunbeam\b\bHi");//SunbeHi

    char ch1='\r';
    char ch2='\b';
    printf("ch1=%d, ch2=%d",ch1,ch2);//
    printf("\n res=%d",'\r'-'\b');//5
                      // 13-8 => 5
}