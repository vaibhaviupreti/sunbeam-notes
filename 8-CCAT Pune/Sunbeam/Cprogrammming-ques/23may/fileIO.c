#include<stdio.h>

int main()
{
    fopen("Hello.txt","w"); //RETURNS POINTER
    FILE * fptr = fopen("Hello.txt","w"); //storing ptr in fptr
    if(fptr==NULL){
        printf("file not created..");
    }
    else{
        char ch;
        printf("Enter the data: ");
        while ((ch=getchar())!=EOF)
        {
            /* write into file char by char */
            putc(ch,fptr);
        }
        fclose(fptr);
        
    }
}