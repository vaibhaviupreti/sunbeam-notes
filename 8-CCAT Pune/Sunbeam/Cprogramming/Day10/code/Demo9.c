#include<stdio.h>
#include<string.h>

int myStrLen(char * ptr)//base add of string => 100
{
    int cnt=0;
               // '\0' != '\0' => 0
              // ptr[5]   
    for(int i=0; ptr[i]!='\0'; i++ )//5
    {
            cnt++;//0+1=>1+1=>2+1=>3+1=>4+1=>5
    }
    return cnt; //returning the string length
} 

int main()
{
    char str1[6]={'a','b','c','d','e','\0'};//stack section  //string
               // 100
    char str2[]={'a','b','c','d','e','\0','f','g','h','i'};
    char str3[5]={'a','b','c','d','e','f','g'};
    char str4[6]={'p','q','r','s','t','\0'};
    //Q. Find the length of string str1?
    //size_t strlen(const char *_Str)
      int len=strlen(str1);
      printf("\n length of str1=%d",len);
      //Note:-strlen function will exclude the '\0' NULL char and returns
      //the length of string as per remaining char in string
    printf("\n str2=%s",str2);//abcde
    printf("\n size of str2=%d",sizeof(str2));//10
    printf("\n lenght of str2=%d",strlen(str2));//5
    printf("\n srt3=%s ",str3);//abcde_garbagevalue
    //Q. Copy string str4 into string str1?
    strcpy(str1,str4);//copy the string of str4 into str1
    printf("\n str1=%s",str1);
    //Q. Write your own strlen function to find out the length of string?
                                                    //5
    printf("\n len of string with myStrLen()=%d",myStrLen(str1));

}