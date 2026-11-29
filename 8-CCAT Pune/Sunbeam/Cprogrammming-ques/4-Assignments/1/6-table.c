#include <stdio.h>

int main(){
    int num=2;
    printf("Enter a number: ");
    scanf("%d",&num);
    printf("Table of %d is : \n",num); //heading
   
   for (int i=1;i<=10;i++){
    // write all format specifiers at once...
       printf("%d x %d = %d\n", num, i, num * i);
   }
}
