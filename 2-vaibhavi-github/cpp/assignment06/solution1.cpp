#include <iostream>
#include <string>
using namespace std;

class Product {
protected:
    int id;
    string title;
    double price;

public:
    Product() : id(0), title(""), price(0.0) {}
    Product(int id, const string& t, double p) : id(id), title(t), price(p) {}

    virtual void acceptRecord() {
        cout << "Enter id: ";
        cin >> id;
        cin.ignore(); // Clear buffer for getline
        cout << "Enter title: ";
        getline(cin, title);
        cout << "Enter price: ";
        cin >> price;
    }

    virtual void printRecord() const {
        cout << "ID: " << id << endl;
        cout << "Title: " << title << endl;
        cout << "Price: " << price << endl;
    }

    virtual double calculatePrice() = 0;
    virtual ~Product() {} // Virtual destructor
};

class Book : public Product {
private:
    string author;

public:
    Book() : Product(), author("") {}
    Book(int id, const string& title, double price, const string& auth)
        : Product(id, title, price), author(auth) {}

    void acceptRecord() override {
        Product::acceptRecord();
        cin.ignore();
        cout << "Enter author: ";
        getline(cin, author);
    }

    void printRecord() const override {
        Product::printRecord();
        cout << "Author: " << author << endl;
    }

    double calculatePrice() override {
        return price * 0.9; // 10% discount
    }
};

class Tape : public Product {
private:
    string artist;

public:
    Tape() : Product(), artist("") {}
    Tape(int id, const string& title, double price, const string& artist)
        : Product(id, title, price), artist(artist) {}

    void acceptRecord() override {
        Product::acceptRecord();
        cin.ignore();
        cout << "Enter artist: ";
        getline(cin, artist);
    }

    void printRecord() const override {
        Product::printRecord();
        cout << "Artist: " << artist << endl;
    }

    double calculatePrice() override {
        return price * 0.95; // 5% discount
    }
};

int menulist() {
    int choice;
    cout << "1. Book\n";
    cout << "2. Tape\n";
    cout << "0. Exit\n";
    cout << "Enter your choice: ";
    cin >> choice;
    return choice;
}

int main() {
    Product* arr[3] = {nullptr};
    double total = 0.0;

    cout << "Select 3 products:\n";

    // Input 3 products
    for (int i = 0; i < 3; i++) {
        cout << "Product " << (i + 1) << ":\n";
        int choice;
        bool validChoice = false;
        while (!validChoice) {
            choice = menulist();
            switch (choice) {
            case 1:
                arr[i] = new Book();
                validChoice = true;
                break;
            case 2:
                arr[i] = new Tape();
                validChoice = true;
                break;
            case 0:
                cout << "Exiting.\n";
                for (int j = 0; j < i; j++) {
                    delete arr[j];
                    arr[j] = nullptr;
                }
                return 0;
            default:
                cout << "Invalid choice! Select 1 or 2.\n";
            }
        }
        arr[i]->acceptRecord();
    }

    // Calculate and print bill
    cout << "\nTotal Bill:\n";
    for (int i = 0; i < 3; i++) {
        arr[i]->printRecord();
        total += arr[i]->calculatePrice();
    }
    cout << "Total Bill: " << total << endl;

    // Free memory
    for (int i = 0; i < 3; i++) {
        delete arr[i];
        arr[i] = nullptr;
    }

    return 0;
}