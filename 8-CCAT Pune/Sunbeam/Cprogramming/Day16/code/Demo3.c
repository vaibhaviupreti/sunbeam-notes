#include<stdio.h>
//append the data into the file
//Note:- It will append the new data into the file without over writing the old data
//of file
int main()
{   
    //1.open file in write mode
    //FILE *fopen(const char *__restrict__ _Filename, const char *__restrict__ _Mode)
    // typedef struct _iobuf FILE;
    FILE * fptr= fopen("Hello.txt", "a");
    //it will find hello.txt file in current folder if found then open in append mode
    //if not found then create the file and then open in append mode

    if(fptr==NULL)
    {
        printf("\n opening the file fails...!");
    }
    else
    {
        //step2. read data from terminal
        char ch;
        printf("\n Enter the data=");
        while((ch=getchar())!=EOF)
        {

            //3. Write into the file
            putc(ch,fptr);

        }
        //4. close the file
        fclose(fptr);

    }

}