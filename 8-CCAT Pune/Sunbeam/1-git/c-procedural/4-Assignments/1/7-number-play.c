// number-play.c
#include <stdio.h>

int main(){
    int number;
    int number2;
    printf("Enter a 4 digit number: ");
    scanf("%d",&number);
    // face
    while(number>0){
        int last = number%10; //find last digit/remainder
        printf("Face value of %d is: %d \n",last,last); //show as face value
        number=number/10; //remove last digit
        //next execution flow (with last digit removed)
    }
    // place value...
    printf("Enter a 4 digit number: ");
    scanf("%d",&number2);
     while(number2>0){
        int last = number2%10; //find last digit/remainder
        printf("Place value of %d is: %d \n",1,last*10); //show as face value
        number2=number2/10; //remove last digit
        //next execution flow (with last digit removed)
    }
    // reverse: by changing decimal place values
  
}