#include <stdio.h>
union stud{
    char sec;
    double a;
};
int main(){
    printf("size : %d",sizeof(union stud));
}