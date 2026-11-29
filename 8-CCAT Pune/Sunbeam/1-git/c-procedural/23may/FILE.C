#include<stdio.h>

int main()
{
    FILE * fptr= fopen("Hello.txt", "w");
    if(fptr==NULL)
    {
        printf("\n opening the file fails...!");
    }
    else
    {
        char ch;
        printf("\n ENter the data=");
        while((ch=getchar())!=EOF)
        {

            putc(ch,fptr);

        }
        fclose(fptr);
    }
}