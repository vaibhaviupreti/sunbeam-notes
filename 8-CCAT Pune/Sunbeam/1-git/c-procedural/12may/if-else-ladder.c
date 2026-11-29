// to find the largest of 3 by if-else ladder

#include <stdio.h>

int main(){
    int num1 = 10, num2 = 20, num3 = 30;
    if(num1>num2 && num1>num3){
        printf("number 1 is the largest");
    }
    else if(num2>num3){
        printf("number 2 is the largest");
    }
    else{
        printf("number 3 is the largest");
    }
}