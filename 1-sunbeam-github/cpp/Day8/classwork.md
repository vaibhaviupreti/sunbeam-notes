##demo1 -- vector class -- push_back() , size() , capacity() , pop_back() , iterator(begin() , end) 

##demo2 -- stack  -- string -- class ( push() , top() , size())
	   queue class ( size() , front() , push()

##demo03 -- map<int ,string> , m1.at() , --m1[101] = "Anil" , size() , iterator , firs() , second() 
//// duplicate keys are not allowed , iterator -- itr->first , itr-second 



##demo4 -- course(cid , name , fees) , paraless ctor(empty) , paraterized ctor , acceptCourse(), displayCourse() , getCid() 
	   student(roll , name , vector<Course*>course_taken ) ,  paraless ctor(empty) , paraterized ctor , acceptStudent(), displayStudent()
	   getRollNo() , void addCourse(Course* course) , vector<Course*> &getCourseTaken();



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
##addDummyCourses(course_list);
course_list.push_back(new Course(1, "C++", 5000));
course_list.push_back(new Course(2, "Java", 7000));
course_list.push_back(new Course(3, "Python", 7000));
course_list.push_back(new Course(4, "DSA", 6000));

##displayAllCourses(course_list); 

##addDummyStudents(student_list);
student_list.push_back(new Student(1, "Anil"));
student_list.push_back(new Student(2, "Mukesh"));
student_list.push_back(new Student(3, "Ramesh"));
student_list.push_back(new Student(4, "Suresh"));
student_list.push_back(new Student(5, "Ram"));
student_list.push_back(new Student(6, "Sham"));

##display student in main itself (no function) 

##purchaseCourse(course_list, student_list);

## displayAllStudentsAlongWithCourseTaken(student_list)

##courseTakenBySpecificStudent(student_list)

*************************************************************

#demo05 -- struct point (xPos , yPos) , aggregate type decln , add pt1 + pt2 --> not OK 

#demo06 -- overloading +operator for point as friend and as a non-member function  ( ctro with default argument ) , printRecord() 

#demo07 -- overloading -operator for point as friend and as a non-member function 

#demo -- overloading == operator as a member and non-member ( res = operator==(c1,c2) , res = c1.operator==(c2)) 

#demo -- overloading post-incr and pre-incr (++) , post-incr ( parameter value) 
	  as a member as well as non member  , post incr-- //c2 = c1.operator++(0); , pre -- c2 = c1.operator++();  


#demo - overloading c2 = c1 + 5 -- as a member and as non-member 

#dem08 -- overloading ostream<< as a friend -- Complex class ( real , imag) , para-less , parameterized , printRecord() 

#demo09 -- same as above -- cout<<c1<<c2;

#demo10 -- overloading extraction operator ( both) , (use reference return as reference)(istream) 

#demo11 -- use return and return as reference 

#demo12 - overloading assignment operator(=) ,overload ostream as well 

#demo13 - overloading assignment operator(=) 

#demo14 - Same as above use reference to avoid copy ctor call 

#demo15 -- Overloading subscript operator  -- Array class -- param-less ctor ( hard code inside ) , operator[] function as member 

#demo16 -- same as above  (using returning  reference) 

##demo creating simple Inner and outer class 

## inner class & outerclass 