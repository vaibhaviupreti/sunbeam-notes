#include<iostream> 
#include<vector> 
using namespace std;

class Course 
{
    private: 
    int cid; 
    string name; 
    double fees; 
    public: 
    Course( void )
    {   }
    Course(int cid , string name , double fees)
    {
        this->cid = cid; 
        this->name = name; 
        this->fees = fees; 
    }
    void acceptCourse( void )
    {
        cout<<"Cid : "; 
        cin>>cid; 
        cout<<"Name : "; 
        cin>>name; 
        cout<<"Fees : "; 
        cin>>fees; 
    }
    void displayCourse( void )
    {
        cout<<"Cid : "<<cid<<endl; 
        cout<<"Name : "<<name<<endl; 
        cout<<"Fees : "<<fees<<endl; 
    }
    int getCid( void )
    {
        return this->cid; 
    }
}; 
class Student
{
    private: 
    int roll; 
    string name; 
    vector<Course*> course_taken; 
    public: 
    Student( void )
    {   }
    Student(int roll , string name)
    {
        this->roll = roll; 
        this->name = name; 
    }
    void acceptStudent( void )
    {
        cout<<"Roll : "; 
        cin>>roll; 
        cout<<"Name : "; 
        cin>>name; 
    }
    void displayStudent( void )
    {
        cout<<"Roll : "<<roll<<endl; 
        cout<<"Name : "<<name<<endl; 
    }
    void addCourse(Course* course)
    {
        course_taken.push_back(course); 
    }
    int getRoll( void )
    {
        return this->roll; 
    }
    vector<Course*> &getCourseTaken()
    {
        return course_taken; 
    }
}; 
void addDummyCourses(vector<Course*> &course_list) 
{
    course_list.push_back(new Course(1, "C++", 5000));
    course_list.push_back(new Course(2, "Java", 7000));
    course_list.push_back(new Course(3, "Python", 7000));
    course_list.push_back(new Course(4, "DSA", 6000));
}
void displayAllCourses(vector<Course*> &course_list)
{
    for(int i = 0 ; i < course_list.size() ; i++)
        course_list[i]->displayCourse( ); 
}
void addDummyStudents(vector<Student*> &student_list)
{
    student_list.push_back(new Student(1, "Anil"));
    student_list.push_back(new Student(2, "Mukesh"));
    student_list.push_back(new Student(3, "Ramesh"));
    student_list.push_back(new Student(4, "Suresh"));
    student_list.push_back(new Student(5, "Ram"));
    student_list.push_back(new Student(6, "Sham"));
}
void purchaseCourse(vector<Course*> &course_list, vector<Student*> &student_list)
{
    bool found = false; 
    int roll; 
    cout<<"Enter the roll : "; 
    cin>>roll; 
    for(int i = 0 ; i < student_list.size( ) ; i++)
    {
        if(roll == student_list[i]->getRoll( ))
        {
            found = true; 
            displayAllCourses(course_list); 
            int cid; 
            cout<<"Enter the cid "; 
            cin>>cid; 
            for(int j = 0 ; j < course_list.size( ) ; j++)
            {
                if(cid == course_list[j]->getCid( ))
                {
                    student_list[i]->addCourse(course_list[j]); 
                }
            }
            break; 
        }
    }
    if(!found)
     cout<<"Student not found"<<endl; 
}
void displayAllStudentsAlongWithCourseTaken(vector<Student*> &student_list) 
{
    for(int i = 0 ; i < student_list.size( ) ; i++)
    {
        student_list[i]->displayStudent( ); 
        displayAllCourses(student_list[i]->getCourseTaken()); 
    }
}
void courseTakenBySpecificStudent(vector<Student*> student_list)
{
    int roll; 
    cout<<"Enter roll: "; 
    cin>>roll; 
    for(int i = 0 ; i < student_list.size( ) ; i++)
    {
        if(roll == student_list[i]->getRoll( ))
        {
            student_list[i]->displayStudent( ); 
            displayAllCourses(student_list[i]->getCourseTaken()); 
        }
    }
}
int menu()
{
    int choice;
    cout << "**********************************************" << endl;
    cout << "0. EXIT" << endl;
    cout << "1. Add Course" << endl;
    cout << "2. Display All Courses" << endl;
    cout << "3. Add Student" << endl;
    cout << "4. Display All Students" << endl;
    cout << "5. Purchase a Course" << endl;
    cout << "6. Display all students with their course taken" << endl;
    cout << "7. Display courses taken by the specific student" << endl;
    cout << "Enter your choice - ";
    cin >> choice;
    cout << "**********************************************" << endl;

    return choice;
} 
int main()
{
    int choice; 
    vector<Course*> course_list; 
    vector<Student*> student_list; 
    while((choice = menu())!=0)
    {
        switch (choice)
        {
        case 1: 
            addDummyCourses(course_list); 
            break;
        case 2: 
            displayAllCourses(course_list); 
            break; 
        case 3: 
            addDummyStudents(student_list); 
            break; 
        case 4: 
             for(int i = 0 ; i < student_list.size() ; i++)
                  student_list[i]->displayStudent( ); 
            break; 
        case 5: 
        purchaseCourse(course_list, student_list); 
        break; 
        case 6: 
        displayAllStudentsAlongWithCourseTaken(student_list); 
        break; 
        case 7: 
        courseTakenBySpecificStudent(student_list); 
        break; 
        default:
            break;
        }
    }
    return 0;
}
