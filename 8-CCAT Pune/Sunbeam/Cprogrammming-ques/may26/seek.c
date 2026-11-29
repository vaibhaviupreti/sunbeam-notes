#include <stdio.h>
int main(){
    FILE * fptr = fopen("Hello.txt","r");

    if (fptr==NULL){
        printf("failed");
    }else{
        // printf("pointer is at %u.",fptr);
        char ch;
        while((ch=getc(fptr))!=EOF){
            putchar(ch);
        printf("\npos====>%d\n",ftell(fptr));
        printf("\nfptr====>%d\n",fptr);

        }
        printf("\npos====>%d\n",ftell(fptr));
        fclose(fptr);

    }
}