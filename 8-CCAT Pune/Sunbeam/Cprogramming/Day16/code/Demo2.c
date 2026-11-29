#include<stdio.h>
#include<stdlib.h>
//reading the file 
int main()
{

    //1. open the file
    FILE * fptr =fopen("Hello.txt","r");
    //r:- it would open the file in read mode if file exists in current directory or path, if
    //file not found then it will return NULL.

    if(fptr==NULL)
    {
        printf("\n Opening the file fails...!");
    }
    else
    {
        char ch;
        //2. Read the data from file
        while((ch=getc(fptr))!=EOF)//end of file
        {
            //3. Print the data on to the terminal / console  
            putchar(ch);

        }
        // 4. close the file
        fclose(fptr);
    }
}