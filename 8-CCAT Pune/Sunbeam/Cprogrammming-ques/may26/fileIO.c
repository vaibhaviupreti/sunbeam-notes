#include <stdio.h>

int main(){
    // returns some pointer value/NULL pointer
    printf("\nopening file in write mode:\n");
    FILE * fptr = fopen("Hello.txt","w"); //overwrited old data

    // checking if NULL ptr is returned
    if(fptr==NULL){
        printf("\nerror in opening/creating file!");
    }
    else{
        //ptr at 0th position in the beginning:
        printf("\nftell %d",ftell(fptr)); 

        char ch; //initialized char ch..

        // asking data from the user
        printf("\nEnter some data:\t");
        
        // matching ascii with EOF
        while((ch=getchar())!=EOF){
            // writing data at pointer location
            putc(ch,fptr);
        }
        
        // closing file after write operation
        fclose(fptr);

        // operation : read data____________________________________________
        
        //reopening file in read mode:
        printf("\nopening file in read mode:\n");
        fopen("Hello.txt","r");

        // printing char in terminal
        printf("\nthe data stored in the file is: ");
        while((ch=getc(fptr))!=EOF){
            putchar(ch);
        }
        printf("\n");

        // closing file after read operation is done
        fclose(fptr);

        // operation : append data____________________________________________
       
        // opening file again
        printf("\nopening file in append mode:\n");
        // fopen("Hello.txt","a");
        FILE * fptr= fopen("Hello.txt", "a"); //start writing from the end of old data

        // checking pointer position
        printf("file ptr is at: %u",fptr);

        // asking user to add more data
        printf("\nPlease add more data in file ");

        while((ch=getchar())!=EOF){
            // appending data after pointer location
            putc(ch,fptr);
            // putchar(ch);
        }
        // closing file after append operation
        fclose(fptr);
    }

}