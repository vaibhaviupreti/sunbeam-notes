#include <stdio.h>

int main(){
    int a=10,b=20,c=30,d=40;
    printf("\n12&&12: %d",12&&12);
    printf("\n12||0:  %d",12||0);
    printf("\n12||0:  %d",12||0);
    printf("checks largest in long way: %d",(a>d)?a:(b>d)?b:(c>d)?c:d);
}