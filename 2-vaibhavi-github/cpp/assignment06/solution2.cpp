# include<iostream>
using namespace std;
class Employee
{
 private:  
 int id;
 double salary;
 public:
 Employee(void):id(0),salary(0)
 {

 }
 Employee(int id , double salary):id(id),salary(salary)
 {

 } 
 void setId(int id)
 {
    this->id=id;
 }
 int getId(void)
 {
    return id;
 }
  void setSalary(double salary)
 {
    this->salary=salary;
 }
 int getSalary(void)
 {
    return salary;
 }
virtual void acceptRecord()
 {
   cout<<"Employee accept record"<<endl;
   //  Employee::setId(20);
   //  Employee::setSalary(200000);
    cout<<"ID =";
    cin>>id;
    cout<<"Salary =";
    cin>>salary;
 }
virtual void displayRecord()
 {
   cout<<"Employee info display"<<endl;
   cout<<"Id ="<<id<<endl;
   cout<<"Salary ="<<salary<<endl;

   // cout<<Employee::getId();
   //  cout<<Employee::getSalary();
 }

};
class Manager:public Employee
{
  private:   
 double bouns;
 public:
 Manager(void)
 {

 }
 Manager(int id, double salary,double bouns):Employee(salary,id),bouns(bouns)
 {

 }  
 void setBouns(double bouns)
 {
    this->bouns=bouns;
 }
 int getBouns(void)
 {
    return bouns;
 } 
 void acceptRecord()
 {
    Employee::acceptRecord();
   //  cout<<"Bouns =";
   //  cin>>bouns;
    //Manager::setBouns(2000);
 }
  void displayRecord()
 {
    Employee::displayRecord();

    // Manager::getBouns();
 }
 void acceptManager()
 {
   cout<<"Manager info accept"<<endl;
    Manager::acceptRecord();
   cout<<"Bouns =";
    cin>>bouns;
 }
 void displayManager()
 {
   cout<<"Manager info dispaly"<<endl;
    Manager::displayRecord();
    cout<<"Bonus ="<<bouns<<endl;
   //  cout<<Manager::getBouns();
 }
};
class Salesman:public Employee
{
    private:
    double commission;
    public:
    Salesman(void)
 {

 }
 Salesman(int id, double salary,double commission):Employee(id,salary),commission(commission)
 {

 }  
 void setCommission(double commission)
 {
    this->commission=commission;
 }
 int getCommission(void)
 {
    return commission;
 } 
 void acceptRecord()
 {
    Employee::acceptRecord();
   //  Employee::setSalary(200000);
    //Manager::setBouns(2000);
 }
  void displayRecord()
 {
   Employee::displayRecord();
   //  cout<<Employee::getId();
   //  cout<<Employee::getSalary();
    // Manager::getBouns();
 }
 void acceptSalesman()
 {
   cout<<"Salesman accept Record"<<endl;
    Salesman::acceptRecord();
    cout<<"Commission =";
    cin>>commission;
 }
 void printSalesman()
 {
   cout<<"salesman  info dispaly"<<endl;
    Salesman::displayRecord();
   cout<<"Commition ="<<commission<<endl;
 }

};
class Salesmanager:public Manager , public Salesman
{
  double commission;
  public:
  Salesmanager(void)
  {

  }
  Salesmanager(int id , double salary ,double bonus,double commission):Manager(),Salesman()
  {

  }
 void acceptRecord()
 {
   cout<<"SalesManager acceptrecord "<<endl;
   // Salesman::acceptSalesman();
   Manager::acceptManager();
    Salesman::acceptSalesman();
 }
 void displayRecord()
 {
   cout<<"SalesManager display info "<<endl;
   // Salesman:: printSalesman();
   Manager::displayManager();
   Salesman:: printSalesman();
 }
};

int main()
{
   Salesmanager e;
    e.acceptRecord();
    e.displayRecord();
   //  e.acceptManager();
   //  e.displayManager();
   
   //  e.setId(30);
   //  e.getId();
 
    return 0;
}