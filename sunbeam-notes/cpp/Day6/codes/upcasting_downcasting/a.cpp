void accept()
{
    cout << "Enter the empid - ";
    cin >> empid;
    cout << "Enter the name - ";
    cin >> name;
    cout << "Enter the salary - ";
    cin >> salary;
}
void display()
{
    cout << "Empid - " << empid << endl;
    cout << "Name - " << name << endl;
    cout << "Salary - " << salary << endl;
}
int main()
{
    Employee **ptr = new Employee *[5];for (int i = 0; i < 6; i++ {
        ptr[i]->accept();}for (int i = 0; i < 5; i++)ptr[i]->display();
}