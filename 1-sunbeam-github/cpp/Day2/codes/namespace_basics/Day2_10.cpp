#include <stdio.h>
namespace na
{
    int num1 = 10;
}
using namespace na;
namespace ntest
{
    void showRecord(void)
    {
        // using namespace na;
        // printf("num1 : %d\n",na::num1);
        printf("num1 : %d\n", num1);
    }
    void printRecord(void)
    {
        // using namespace na;
        // printf("num1 : %d\n",na::num1);
        printf("num1 : %d\n", num1);
    }
    void displayRecord(void)
    {
        // using namespace na;
        // printf("num1 : %d\n",na::num1);
        printf("num1 : %d\n", num1);
    }
}

int main()
{
    // ntest::showRecord();
    // ntest::displayRecord();
    // ntest::printRecord();
    using namespace ntest; 
    showRecord( ); 
    displayRecord( ); 
    printRecord( ); 
    return 0;
}

/*
namespace na
{
    int num1 = 10;
}
using namespace na;
void showRecord( void )
{
    //using namespace na;
    //printf("num1 : %d\n",na::num1);
    printf("num1 : %d\n",num1);
}
void printRecord( void )
{
    //using namespace na;
    //printf("num1 : %d\n",na::num1);
    printf("num1 : %d\n",num1);
}
void displayRecord( void )
{
    //using namespace na;
    //printf("num1 : %d\n",na::num1);
    printf("num1 : %d\n",num1);
}
int main()
{
    ::showRecord( );
    ::displayRecord( );
    ::printRecord( );
    return 0;
}
*/