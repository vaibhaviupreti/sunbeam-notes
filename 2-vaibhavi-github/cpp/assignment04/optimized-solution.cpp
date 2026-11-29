// Assignment:5
// Q1. Create a class Date with data memebrs day,month and year.
// Cretae a class Person with data members name,address and birthdate. The birthdate should be of type Date.
// Create a class Student with data members id, marks , course and joining date , end date .

// The joining date and end date should be of type date. Implement above classes. Test all functionalities in main(). (Note Only Perform the Association in the above case. No need of Inheritance)

#include <iostream>
using namespace std;
class Date{
    private:
    int day;
    int month;
    int year;
    public:
    Date():day(0),month(0),year(0){
        // cout<<"parameterless constructor Date"<<endl;
    }
     Date(int day,int month,int year):day(day),month(month),year(year){
        // cout<<"parameterized constructor Date"<<endl;
    }
    void printDate(){
        cout<<"Date: "<<day<<"-"<<month<<"-"<<year<<endl;
    }
    void acceptDate(){
        cout<<"Day: ";
        cin>>day;
        cout<<"Month: ";
        cin>>month;
        cout<<"Year: ";
        cin>>year;
    }
};

class Person{
    string name;
    string address;
    Date birthdate;
    public:
    Person():name("Ketan"),address("Sunbeam Karad"),birthdate(){}
    Person(string name, string address, int day,int month,int year):name(name),address(address),birthdate(day,month,year){}

    void showPersonDetails(){
        cout<<"person details"<<endl;
        cout<<"---------------"<<endl;
        cout<<"name: "<<name<<endl;
        cout<<"address: "<<address<<endl;
        cout<<"Birth ";
        this->birthdate.printDate();
        cout<<""<<endl;
    }
    void enterPersonDetails(){
        cout<<"Enter person details: "<<endl;
        cout<<"---------------"<<endl;
        cout<<"Person name: ";
        cin>>name;
        cout<<"Personal address: ";
        cin>>address;
        cout<<"Birthdate "<<endl;
        this->birthdate.acceptDate();
    }
};
class Student{
    private:
    int id;
    int marks;
    string course;
    Date joiningDate;
    Date endDate; 
    Person p;
    public:
    Student():id(1),marks(100),course("DAC"){}//,joiningDate(),endDate(){}
    
    // Student(int id,int marks,string course,int dd,int mm,int yy,int day,int month,int year):id(id),marks(marks),course(course),joiningDate(dd,mm,yy),endDate(day,month,year){}
    
    // Student(int id,int marks,string course, Date joiningDate,Date endDate):id(id),marks(marks),course(course),joiningDate(joiningDate),endDate(endDate){}
    
    Student(int id,int marks,string course):id(id),marks(marks),course(course){}
     void showStudentDetails(){
        cout<<"Student Details"<<endl;
        cout<<"---------------"<<endl;
        cout<<"ID_: "<<id<<endl;
        cout<<"Marks: "<<marks<<endl;
        cout<<"Course: "<<course<<endl;
        cout<<"Joining ";
        this->joiningDate.printDate();
        cout<<"End ";
        this->endDate.printDate();
        cout<<""<<endl;
        this->p.showPersonDetails();
    }
     void enterStudentDetails(){
        // int id,int marks,string course,int dd,int mm,int yy,int day,int month,int year
        cout<<"Enter student details: "<<endl;
        cout<<"ID: ";
        cin>>id;
        cout<<"Marks: ";
        cin>>marks;
        cout<<"Course: ";
        cin>>course;
        cout<<"Enter joining date details below: "<<endl;
        this->joiningDate.acceptDate();
        cout<<"Enter end date details below: "<<endl;
        this->endDate.acceptDate();
        cout<<"enter students personal details"<<endl;
        this->p.enterPersonDetails();
    }
};
int main(){
    // Date dd;
    // dd.printDate();

// #person_operations
    // person p1 : with default/parameterless constructor and getter, setter functions
    // Person p1;
    // p1.showPersonDetails();

    // person p2 with parameterized constructor
    // Person p2("Ketan","Karad",2,2,2);
    // p2.showPersonDetails();

    // Getting person details from user/terminal
    // p1.enterPersonDetails();
    // p1.showPersonDetails();


// #student_operations
    // Student s1 : with default/parameterless constructor and getter, setter functions
    // Student s1;
    // s1.showStudentDetails();

    // Student s2 with parameterized constructor
    // Student s2(1,200,"DAC",8,9,2025,20,2,2026); //test from here
    // s2.showStudentDetails();

    // Getting student details from user/terminal
    Student s2;
    // s2.enterStudentDetails();
    // cout<<"displaying students details with personal details: "<<endl;
    s2.showStudentDetails();
}