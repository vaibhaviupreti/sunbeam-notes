#include<iostream>
#include<vector>
using namespace std;
class Employee
{
protected:
int id;
double salary;
public:
Employee(void)
{

}
Employee(int id , double salary)
{
    // this->id=id;
    // this->salary=salary;
}

virtual void accept()
{
    cout<<" Enter ID = ";
    cin>>id;
    cout<<"Enter Salary =";
    cin>>salary;
}
virtual void display()
{
    cout<<"Id ="<<id<<endl;
    cout<<"Salary ="<<salary<<endl;
}
// virtual ~Employee()
//     {
    
//     }
};
class Manager:virtual public Employee
{
    protected:
 double bonus;
//  vector<Employee*> employee_taken;
 public:
 Manager(void)
 {

 }
 Manager(int id ,double salary,double bouns):Employee(id,salary),bonus(bonus)
 {
    // this->bonus=bouns;
 }
void accept()
    {
        acceptManager();
    }

    void display()
    {
        displayManager();
    }
protected:
void acceptManager()
    {
         Employee::accept();
        cout << "Enter the bonus - ";
        cin >> bonus;
    }
    void displayManager()
    {
         Employee::display();
        cout << "Bonus - " << bonus << endl;
    }
    //  virtual ~Manager()
    // {
    //     // cout << "~Manager()" << endl;
    // }
};
class Salesman:virtual public Employee
{  
    protected:
   int commission;
   public:
   Salesman(void)
   {

   }
   Salesman(int id, double salary, double commission):Employee(id,salary),commission(commission)
   {
    // this->commission=commission;
   }
    void accept()
    {
        acceptSalesman();
    }
    void display()
    {
        displaySalesman();
    }
   protected:
    void acceptSalesman()
    {
         Employee::accept();
        cout << "Enter the Commission - ";
        cin >> commission;
    }
    void displaySalesman()
    {
        Employee::display();
        cout << "Commission - " << commission << endl;
    }
    //  virtual ~Salesman()
    // {

    // }

};
class Salesmanager : public  Manager , public  Salesman
{
    public:
    Salesmanager(void)
    {
    }
    Salesmanager(int id ,double salary,double bonus,double commission)
    {
        this->id=id;
        this->salary=salary;
        this->bonus=bonus;
        this->commission=commission;
    }
    void accept()
    {
        acceptManager();
        acceptSalesman();
    }
    void display()
    {
       
        displayManager();
        displaySalesman();
    }
    // virtual ~ Salesmanager()
    // {

    // }

};
int menulist()
{
    int choice;
cout << "0. EXIT" << endl;
    cout << "1. Add Manager" << endl;
    cout << "2. Add salesman" << endl;
    cout << "3. Add Salesmanager" << endl;
    cout << "4. Display the count of all employee with respect to disigination" << endl;
    cout << "5. Display all manager" << endl;
    cout << "6. Display all salesman" << endl;
    cout << "7. Display all salesmanager" << endl;
    cout << "Enter your choice - ";
    cin >> choice;
    return choice;
}
int main()
{
    int choice;
    vector<Manager>manager_list;
    vector<Salesman>salesman_list;
    vector<Salesmanager>salesmanager_list;
 while ((choice = menulist())!=0)
 {
    switch(choice)
    {
        case 1:
        {
             Manager m;
             m.accept();
             manager_list.push_back(m);
        }
             break;

        case 2:
        {
             Salesman s;
             s.accept();
             salesman_list.push_back(s);
        }
             break; 

        case 3:
        {
             Salesmanager sm;
             sm.accept();
             salesmanager_list.push_back(sm);
        }
             break;  
        case 4:
        {
             if(manager_list.size()==0 && salesman_list.size()==0 && salesmanager_list.size()==0 ) 
             {
                cout<<"No Employee Found";
                break;
             }  
            cout<<"Total Manager ="<<manager_list.size()<<endl;
             cout<<"Total Salesman ="<<salesman_list.size()<<endl; 
              cout<<"Total Salesmanager ="<<salesmanager_list.size()<<endl; 
            }
              break;          
    
    case 5:
    {
         if(manager_list.size()==0)
         {
           cout<<"No manager found";
           break;
         }
         for(int i=0;i<manager_list.size();i++)
         {
            manager_list[i].display();
         }
        }
         break;

     case 6:
    {
         if(salesman_list.size()==0)
         {
           cout<<"No salesman found";
           break;
         }
         for(int i=0;i<salesman_list.size();i++)
         {
            salesman_list[i].display();
         }
        }
         break; 

    case 7:
    {
         if(salesmanager_list.size()==0)
         {
           cout<<"No salesmanager found";
           break;
         }
         for(int i=0;i<salesmanager_list.size();i++)
         {
            salesmanager_list[i].display();
         }
        }
         break;     
        
 
         default :
               cout<<" invalid choice";
               break;
     
        } 
    }
 return 0;
}
