#include<iostream> 
#include<fstream>
#include<sstream>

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
void write( void )
{
    ofstream fout("file2.txt",ios::app); 
    Employee e; 
    e.accept( );
    fout<<e.getId()<<","<<e.getName()<<","<<e.getSalary()<<endl; 
    fout.close( ); 
}
void read( void )
{
    ifstream fin("file2.txt"); 
    string line; 
    while(getline(fin , line))
    {
        //cout<<line;
        stringstream data(line);  //"1,Rohan,1000"
        string id , name , salary; 
        getline(data,id,','); //"1" 
        getline(data,name,',');// "Rohan"
        getline(data,salary,',');  //"1000"
        Employee e(stoi(id) , name , stod(salary)); 
        e.display( ); 
    }
    fin.close( ); 
}
int main()
{
    //write( ); 
    read( ); 
    return 0;
}
