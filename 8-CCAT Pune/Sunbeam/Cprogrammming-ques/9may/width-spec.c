#include <stdio.h>

int main(){
    int num1=10; //2char
    double num2=23.456; //6 char
    printf("No1: %d,Num2: %lf",num1,num2);
    printf("\n%d",num1);
    // printf("\nnum2 'no round off' and 10 spaces before it.....\n%16lf",num2); //6char+10extra- whitespace limited to 7 b/c output takes 9 char. [_______23.456000] -if limit is not given then whole number  gets printed then remaining space is given to whitespaces(whitespaces on left)
    // printf("\nnum2 'round off to 3 decimal' no's and 10 spaces before it.....\n%16.3lf",num2); //6char digits and . +10 white spaces [__________23.456]
    printf("\nnum2 'round off to 2 decimal' no's and 10 spaces before it.....\n%16.2lf",num2); //5char+rest 11 whitespaces [___________23.46]
    
    printf("integer with whitespaces %-4dHI!",num1);//displays:10  HI (hi takes 2 whitespaces-so whitespaces will be given after whole string is printed.)
}
