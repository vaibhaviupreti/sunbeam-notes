#include <stdio.h>

enum week{sun=1,mon};
// int x;

int main(){
    // x=10;
    enum week ch;
    printf("enter 1 or 2: ");
    scanf("%d",&ch);

    switch (ch){
        case sun:
        printf("sunday");
        break;

        case mon:
        printf("monday");
        printf("\nsizeof(ch) is: %d",sizeof(ch));
        break;

        default:
        printf("none");

    }
    printf("\nsizeof(week) is: %d",sizeof(enum week));
}