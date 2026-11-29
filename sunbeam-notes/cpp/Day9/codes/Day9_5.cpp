#include<iostream> 
#include<fstream>
#include<sstream>
#include<vector>    

using namespace std; 
class Employee
{
    private: 
    int empid; 
    string name; 
    double salary; 
    public: 
    Employee( void )
    {   }
    Employee(int empid , string name , double salary)
    {
        this->empid = empid; 
        this->name = name; 
        this->salary = salary; 
    }
    void accept( void )
    {
        cout<<"Name : "; 
        cin>>name; 
        cout<<"Empid : "; 
        cin>>empid; 
        cout<<"Salary : "; 
        cin>>salary; 
    }
    void display( void )
    {
        cout<<"Name : "<<name<<endl; 
        cout<<"Empid : "<<empid<<endl; 
        cout<<"Salary : "<<salary<<endl; 
    }
    int getId( void )
    {
        return this->empid; 
    }
    string getName( void )
    {
        return this->name; 
    }
    double getSalary( void )
    {
        return this->salary; 
    }
}; 

void loadEmployees(vector<Employee*> &emp_list)
{
    ifstream fin("file2.txt"); 
    string line; 
    while(getline(fin , line))
    {
        //cout<<line; 
        stringstream data(line);
        string id , name , salary; 
        getline(data,id,','); 
        getline(data,name,',');
        getline(data,salary,','); 
        
        emp_list.push_back(new Employee(stoi(id) , name , stod(salary))); 
    }
    fin.close(); 
}
int findEmp(vector<Employee*> &emp_list)
{
    int id; 
    cout<<"Enter the id : "; 
    cin>>id; 
    for(int i = 0 ; i < emp_list.size( ) ; i ++)
    {
        if(id == emp_list[i]->getId())
        {
            return i; 
        }
    }
    return -1; 
}
void saveEmployees(vector<Employee*> &emp_list)
{   
    ofstream fout("file2.txt"); 
    for(int i = 0 ; i < emp_list.size( ) ; i++)
    {
        Employee *employee = new Employee( ); 
        employee = emp_list[i]; 
        fout<<employee->getId()<<","<<employee->getName()<<","<<employee->getSalary()<<endl; 
    }
    fout.close( ); 
}
int menu()
{
    cout << "***************************" << endl;
    int choice;
    cout << "0. EXIT" << endl;
    cout << "1. Add Employee" << endl;
    cout << "2. Display All Employees" << endl;
    cout << "3. Find Employee" << endl;
    cout << "4. Delete Employee" << endl;
    cout << "Enter your choice - ";
    cin >> choice;
    cout << "***************************" << endl;
    return choice;
}
int main()
{
    int choice; 
    vector<Employee*> emp_list; 
    loadEmployees(emp_list);
    while((choice = ::menu( ))!=0)
    {
        switch (choice)
        {
        case 1: 
        {
            Employee *employee = new Employee( ); 
            employee->accept( ); 
            emp_list.push_back(employee); 
        }
        break;
        case 2:
        for(int i = 0 ; i < emp_list.size( ) ; i++)
        {
            emp_list[i]->display( ); 
        } 
        break; 
        case 3:
        {
            int index = findEmp(emp_list); 
            if(index!=-1)
            {
                emp_list[index]->display( ); 
            }
            else 
              cout<<"Employee not found"<<endl; 
        } 
        break; 
        case 4: 
        {
            int index = findEmp(emp_list); 
            if(index!=-1)
            {
                delete emp_list[index]; 
                emp_list.erase(emp_list.begin( ) + index); 
            }
            else 
              cout<<"Employee not found"<<endl; 
        }
        break; 
        default:
            break;
        }
    }
    saveEmployees(emp_list); 
    return 0;
}
