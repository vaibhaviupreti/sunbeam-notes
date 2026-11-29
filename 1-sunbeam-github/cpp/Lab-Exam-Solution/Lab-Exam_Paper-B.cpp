#include <iostream>
#include <vector>
#include <string>
using namespace std;

// ---------------- Base Class : Person ----------------
class Person {
protected:
    string name;
    int age;

public:
    Person() {}
    Person(string n, int a) : name(n), age(a) {}

    void setName(string n) { name = n; }
    void setAge(int a) { age = a; }

    string getName() const { return name; }
    int getAge() const { return age; }
};

// ---------------- Class : Tour ----------------
class Tour {
private:
    string destination;
    double package_cost;

public:
    Tour() {}
    Tour(string dest, double cost) : destination(dest), package_cost(cost) {}

    string getDestination() const { return destination; }
    double getCost() const { return package_cost; }
};

// ---------------- Derived Class : Customer ----------------
class Customer : public Person {
private:
    int customer_id;
    string mobile;
    vector<Tour*> bookedTours;

public:
    Customer() {}
    Customer(int id, string n, int a, string mob) : Person(n, a), customer_id(id), mobile(mob) {}

    int getId() const { return customer_id; }
    string getMobile() const { return mobile; }

    void bookTour(Tour* tour);
    void displayBookedTours() const;

    vector<Tour*> getBookedTours() const { return bookedTours; }
};

// ---------------- Customer Functions ----------------
void Customer::bookTour(Tour* tour) {
    bookedTours.push_back(tour);
}

void Customer::displayBookedTours() const {
    cout << "Customer Name : " << name << endl;
    cout << "Age           : " << age << endl;
    cout << "Customer ID   : " << customer_id << endl;
    cout << "Mobile        : " << mobile << endl;
    cout << "Booked Tours:" << endl;

    if(bookedTours.empty()) {
        cout << "   (No tours booked)" << endl;
    } else {
        for (Tour* t : bookedTours) {
            cout << "   - " << t->getDestination() << " (Cost: " << t->getCost() << ")" << endl;
        }
    }
    cout << "-----------------------------------" << endl;
}

// ---------------- Main Program ----------------
int main() {
    vector<Customer*> customers;
    vector<Tour*> tours;

    int choice;
    do {
        cout << "\n===== Travel Agency Booking System =====\n";
        cout << "1. Add a new Customer\n";
        cout << "2. Add a new Tour Package\n";
        cout << "3. Book a Tour for a Customer\n";
        cout << "4. Display Specific Customer and their Tours\n";
        cout << "5. Display All Customers and their Tours\n";
        cout << "6. Display Customer who spent the most on Tours (Difficult)\n";
        cout << "0. Exit\n";
        cout << "Enter choice: ";
        cin >> choice;

        switch(choice) {
            case 1: {
                int id, age;
                string name, mobile;
                cout << "Enter Customer ID: ";
                cin >> id;
                cin.ignore();
                cout << "Enter Name: ";
                getline(cin, name);
                cout << "Enter Age: ";
                cin >> age;
                cout << "Enter Mobile: ";
                cin >> mobile;

                customers.push_back(new Customer(id, name, age, mobile));
                cout << "Customer added successfully!\n";
                break;
            }

            case 2: {
                string dest;
                double cost;
                cin.ignore();
                cout << "Enter Destination: ";
                getline(cin, dest);
                cout << "Enter Package Cost: ";
                cin >> cost;

                tours.push_back(new Tour(dest, cost));
                cout << "Tour package added successfully!\n";
                break;
            }

            case 3: {
                if(customers.empty() || tours.empty()) {
                    cout << "Add customers and tours first!\n";
                    break;
                }
                string cname;
                cin.ignore();
                cout << "Enter Customer Name: ";
                getline(cin, cname);

                Customer* foundCustomer = nullptr;
                for(Customer* c : customers) {
                    if(c->getName() == cname) {
                        foundCustomer = c;
                        break;
                    }
                }
                if(!foundCustomer) {
                    cout << "Customer not found!\n";
                    break;
                }

                cout << "Available Tours:\n";
                for(size_t i=0; i<tours.size(); i++) {
                    cout << i+1 << ". " << tours[i]->getDestination()
                         << " (Cost: " << tours[i]->getCost() << ")\n";
                }

                int tourChoice;
                cout << "Enter tour number to book: ";
                cin >> tourChoice;

                if(tourChoice < 1 || tourChoice > (int)tours.size()) {
                    cout << "Invalid choice!\n";
                } else {
                    foundCustomer->bookTour(tours[tourChoice-1]);
                    cout << "Tour booked successfully!\n";
                }
                break;
            }

            case 4: {
                if(customers.empty()) {
                    cout << "No customers added yet!\n";
                    break;
                }
                string cname;
                cin.ignore();
                cout << "Enter Customer Name: ";
                getline(cin, cname);

                bool found = false;
                for(Customer* c : customers) {
                    if(c->getName() == cname) {
                        c->displayBookedTours();
                        found = true;
                        break;
                    }
                }
                if(!found) cout << "Customer not found!\n";
                break;
            }

            case 5: {
                if(customers.empty()) {
                    cout << "No customers added yet!\n";
                } else {
                    for(Customer* c : customers) {
                        c->displayBookedTours();
                    }
                }
                break;
            }

            case 6: {
                if(customers.empty()) {
                    cout << "No customers added yet!\n";
                    break;
                }

                Customer* richest = nullptr;
                double maxSpent = 0;

                for (Customer* c : customers) {
                    double total = 0;
                    for (Tour* t : c->getBookedTours()) {
                        total += t->getCost();
                    }
                    if (total > maxSpent) {
                        maxSpent = total;
                        richest = c;
                    }
                }

                if (richest) {
                    cout << "\nCustomer who spent the most:\n";
                    richest->displayBookedTours();
                    cout << "Total Spent: " << maxSpent << endl;
                } else {
                    cout << "No tours booked yet!\n";
                }
                break;
            }

            case 0:
                cout << "Exiting program...\n";
                break;

            default:
                cout << "Invalid choice! Try again.\n";
        }

    } while(choice != 0);

    for(Customer* c : customers) delete c;
    for(Tour* t : tours) delete t;

    return 0;
}

