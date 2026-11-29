#include <iostream>
using namespace std;

// enum Week
// {
//     SUN = 1,
//     MON,
//     TUE,
//     WED,
//     THU,
//     FRI,
//     SAT
// };

// enum ArithmeticOperations
// {
//     EXIT,
//     ADD,
//     SUB,
//     MUL,
//     DIV
// };

// enum eCommerce
// {
//     EXIT,
//     LOGIN,
//     REGISTER
// };

enum EMenu
{
    EXIT,
    ADD_STUDENT,
    DISPLAY_STUDENTS,
    FIND_STUDENT
};
int main()
{
    int choice;
    cout<<"Enter the choice : "; 
    cin>>choice; // 0  
    switch (choice)
    {
    case EXIT: // case 0: 
        cout<<"Exit"<<endl; 
        break;
    case ADD_STUDENT:
        cout<<"ADD_STUDENT"<<endl; 
        break;
    case DISPLAY_STUDENTS:
        cout<<"DISPLAY_STUDENTS"<<endl;
        break;
    case FIND_STUDENT:
        cout<<"FIND_STUDENT"<<endl;
        break;
    }
    return 0;
}