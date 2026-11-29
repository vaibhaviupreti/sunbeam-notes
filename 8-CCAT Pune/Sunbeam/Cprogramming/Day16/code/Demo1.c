#include<stdio.h>

//write data in to the file
//Note:- in case of write operation previous data within file will be over writtent by 
//new data into the file.
int main()
{
    
    //1.open file in write mode
    //FILE *fopen(const char *__restrict__ _Filename, const char *__restrict__ _Mode)
    // typedef struct _iobuf FILE;
    FILE * fptr= fopen("Hello.txt", "w");
    //it will find hello.txt file in current folder if found then open in write mode
    //if not found then create the file and then open in write mode

    if(fptr==NULL)
    {
        printf("\n opening the file fails...!");
    }
    else
    {
        //step2. read data from terminal
        char ch;
        printf("\n ENter the data=");
        while((ch=getchar())!=EOF)
        {

            //3. Write into the file
            putc(ch,fptr);

        }
        //4. close the file
        fclose(fptr);

    }

}