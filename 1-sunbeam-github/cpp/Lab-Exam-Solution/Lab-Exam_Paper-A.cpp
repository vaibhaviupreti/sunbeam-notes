#include <iostream>
#include <string>
#include <vector>
using namespace std;

// ---------------- User-defined Exception ----------------
class InvalidFeeException {
public:
    string message;

    InvalidFeeException() {
        message = "Invalid input! Fee or price cannot be negative.";
    }

    string getMessage() const {
        return message;
    }
};

// ---------------- Abstract Base Class ----------------
class Appointment {
protected:
    string patientName;
    string patientID;
    string mobileNo;
    double totalBill;
    string consultationType;

public:
    Appointment() : totalBill(0) {}

    virtual void acceptDetails() = 0;
    virtual void calculateTotalBill() = 0;

    virtual void displayBill() const {
        cout << "\n----- Hospital Appointment Bill -----\n";
        cout << "Consultation Type : " << consultationType << endl;
        cout << "Patient Name      : " << patientName << endl;
        cout << "Patient ID        : " << patientID << endl;
        cout << "Mobile Number     : " << mobileNo << endl;
        cout << "Total Bill        : " << totalBill << " Rs" << endl;
        cout << "-------------------------------------\n";
    }

    virtual ~Appointment() {}
};

// ---------------- Derived Class : General Consultation ----------------
class GeneralConsultation : public Appointment {
private:
    string doctorName;
    double consultationFee;

public:
    void acceptDetails() override {
        consultationType = "General Consultation";
        cin.ignore();
        cout << "Enter Patient Name: ";
        getline(cin, patientName);
        cout << "Enter Patient ID: ";
        getline(cin, patientID);
        cout << "Enter Mobile Number: ";
        getline(cin, mobileNo);
        cout << "Enter Doctor Name: ";
        getline(cin, doctorName);
        cout << "Enter Consultation Fee: ";
        cin >> consultationFee;
        if (consultationFee < 0) throw InvalidFeeException();
    }

    void calculateTotalBill() override {
        totalBill = consultationFee + 0.05 * consultationFee;
    }

    void displayBill() const override {
        Appointment::displayBill();
        cout << "Doctor Name       : " << doctorName << endl;
        cout << "-------------------------------------\n";
    }
};

// ---------------- Derived Class : Specialist Consultation ----------------
class SpecialistConsultation : public Appointment {
private:
    string doctorName;
    string specialization;
    double consultationFee;

public:
    void acceptDetails() override {
        consultationType = "Specialist Consultation";
        cin.ignore();
        cout << "Enter Patient Name: ";
        getline(cin, patientName);
        cout << "Enter Patient ID: ";
        getline(cin, patientID);
        cout << "Enter Mobile Number: ";
        getline(cin, mobileNo);
        cout << "Enter Specialist Doctor Name: ";
        getline(cin, doctorName);
        cout << "Enter Specialization: ";
        getline(cin, specialization);
        cout << "Enter Consultation Fee: ";
        cin >> consultationFee;
        if (consultationFee < 0) throw InvalidFeeException();
    }

    void calculateTotalBill() override {
        totalBill = consultationFee + 0.10 * consultationFee;
    }

    void displayBill() const override {
        Appointment::displayBill();
        cout << "Specialist Doctor : " << doctorName << endl;
        cout << "Specialization    : " << specialization << endl;
        cout << "-------------------------------------\n";
    }
};

// ---------------- Derived Class : Diagnostic Consultation ----------------
class DiagnosticConsultation : public Appointment {
private:
    string doctorName;
    double consultationFee;

    // ✅ Inner class for representing a diagnostic test
    class Test {
    private:
        string testName;
        double testPrice;

    public:
        Test(string name, double price) {
            testName = name;
            testPrice = price;
        }

        string getName() const {
            return testName;
        }

        double getPrice() const {
            return testPrice;
        }
    };

    vector<Test> tests;

public:
    void acceptDetails() override {
        consultationType = "Diagnostic Consultation";
        cin.ignore();
        cout << "Enter Patient Name: ";
        getline(cin, patientName);
        cout << "Enter Patient ID: ";
        getline(cin, patientID);
        cout << "Enter Mobile Number: ";
        getline(cin, mobileNo);
        cout << "Enter Doctor Name: ";
        getline(cin, doctorName);
        cout << "Enter Consultation Fee: ";
        cin >> consultationFee;
        if (consultationFee < 0) throw InvalidFeeException();

        int n;
        cout << "Enter number of diagnostic tests: ";
        cin >> n;
        cin.ignore();

        for (int i = 0; i < n; i++) {
            string name;
            double price;

            cout << "Enter Test " << (i + 1) << " Name: ";
            getline(cin, name);
            cout << "Enter Test " << (i + 1) << " Price: ";
            cin >> price;
            if (price < 0) throw InvalidFeeException();
            cin.ignore();

            tests.push_back(Test(name, price));
        }
    }

    void calculateTotalBill() override {
        double subtotal = consultationFee;
        for (int i = 0; i < tests.size(); i++) {
            subtotal += tests[i].getPrice();
        }
        totalBill = subtotal + 0.12 * subtotal;
    }

    void displayBill() const override {
        Appointment::displayBill();
        cout << "Doctor Name       : " << doctorName << endl;
        cout << "Consultation Fee  : " << consultationFee << " Rs" << endl;
        cout << "Diagnostic Tests  :\n";
        for (int i = 0; i < tests.size(); i++) {
            cout << "   - " << tests[i].getName() << " : " << tests[i].getPrice() << " Rs\n";
        }
        cout << "-------------------------------------\n";
    }
};

// ---------------- Main Menu ----------------
int main() {
    int choice;
    Appointment* appointment = nullptr;

    do {
        cout << "\n===== Hospital Appointment System =====\n";
        cout << "1. General Consultation\n";
        cout << "2. Specialist Consultation\n";
        cout << "3. Diagnostic Consultation\n";
        cout << "4. Exit\n";
        cout << "Enter choice: ";
        cin >> choice;

        try {
            switch (choice) {
                case 1:
                    appointment = new GeneralConsultation();
                    break;
                case 2:
                    appointment = new SpecialistConsultation();
                    break;
                case 3:
                    appointment = new DiagnosticConsultation();
                    break;
                case 4:
                    cout << "Exiting program...\n";
                    continue;
                default:
                    cout << "Invalid choice! Try again.\n";
                    continue;
            }

            // Use polymorphic function calls (no casting!)
            appointment->acceptDetails();
            appointment->calculateTotalBill();
            appointment->displayBill();

            delete appointment;
        } catch (InvalidFeeException &e) {
            cout << "Error: " << e.getMessage() << endl;
            delete appointment;
        }

    } while (choice != 4);

    return 0;
}
