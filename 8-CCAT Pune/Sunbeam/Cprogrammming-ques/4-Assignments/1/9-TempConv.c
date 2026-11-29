#include <stdio.h>

int main(){
    double fahren;
    printf("enter value in fahrenheit: ");
    scanf("%d",&fahren);
    double celcius=5/9*(fahren-32);
    printf("The temperature conversion in fahrenheit for %d is: %d",fahren,celcius);
}