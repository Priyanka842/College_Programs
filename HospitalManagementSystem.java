import java.util.Scanner;

class Person {
    public int personId;
    public String name;

    public Person(int personId, String name) {
        this.personId = personId;
        this.name = name;
    }
}

class Patient extends Person {
    public String ailmentType;
    public boolean isInsured;
    public String medication;
    public int quantity;

    public Patient(int personId, String name, String ailmentType, boolean isInsured, String medication, int quantity) {
        super(personId, name);
        this.ailmentType = ailmentType;
        this.isInsured = isInsured;
        this.medication = medication;
        this.quantity = quantity;
    }

    public void prescribeMedicine(String medicineName, int quantity, Medicine[] medicines) throws OutOfStockException {
        for (Medicine medicine : medicines) {
            if (medicine.medicineName.equals(medicineName)) {
                if (medicine.stockQuantity >= quantity) {
                    medicine.reduceStock(quantity);
                    this.medication = medicineName;
                    this.quantity = quantity;
                    System.out.println("Medicine prescribed successfully for " + name);
                } else {
                    throw new OutOfStockException("Insufficient stock for " + medicineName);
                }
                return;
            }
        }
        System.out.println("Medicine not found.");
    }

    public void calculateCharges(int daysAdmitted) {
        double baseCharge = 500 * daysAdmitted;
        double finalCharge = isInsured ? baseCharge * 0.9 : baseCharge;
        System.out.println("Hospital charges for " + name + ": " + finalCharge);
    }
}

class Doctor extends Person {
    public String specialization;
    public int patientsAssigned;

    public Doctor(int personId, String name, String specialization, int patientsAssigned) {
        super(personId, name);
        this.specialization = specialization;
        this.patientsAssigned = patientsAssigned;
    }

    public void calculateSalary(int daysWorked) {
        double baseSalary = 1000 * daysWorked;
        double finalSalary = patientsAssigned > 3 ? baseSalary + 2000 : baseSalary;
        System.out.println("Doctor's salary for " + name + ": " + finalSalary);
    }
}

class Medicine {
    public String medicineName;
    public String category;
    public int stockQuantity;

    public Medicine(String medicineName, String category, int stockQuantity) {
        this.medicineName = medicineName;
        this.category = category;
        this.stockQuantity = stockQuantity;
    }

    public void reduceStock(int quantity) {
        this.stockQuantity -= quantity;
    }

    public void displayStock() {
        System.out.println("Medicine: " + medicineName + ", Category: " + category + ", Stock Available: " + stockQuantity);
    }
}

class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {
        // Define example lists of doctors, patients, and medicines
        Doctor[] doctors = {
            new Doctor(1, "Dr. Brown", "Cardiology", 4),
            new Doctor(3, "Dr. Green", "Neurology", 2),
            new Doctor(5, "Dr. Black", "Orthopedics", 6),
            new Doctor(7, "Dr. Grey", "Dermatology", 1),
            new Doctor(9, "Dr. White", "General Medicine", 3)
        };

        Patient[] patients = {
            new Patient(2, "John Doe", "Fever", true, "Paracetamol", 2),
            new Patient(4, "Alice Smith", "Infection", true, "Amoxicillin", 1),
            new Patient(6, "Bob Johnson", "Diabetes", true, "Mdininin", 1),
            new Patient(8, "Carol White", "Arthritis", false, "Ibuprofen", 1),
            new Patient(10, "Eve Brown", "Hypertension", true, "Aspirin", 1)
        };

        Medicine[] medicines = {
            new Medicine("Paracetamol", "Analgesic", 10),
            new Medicine("Amoxicillin", "Antibiotic", 3),
            new Medicine("Aspirin", "Analgesic", 0),
            new Medicine("Ibuprofen", "Anti-inflammatory", 3),
            new Medicine("Mdininin", "Antidiabetic", 12)
        };

        // Scanner for user input
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Select an option:");
            System.out.println("1. Display Records");
            System.out.println("2. Add a New Person");
            System.out.println("3. Prescribe Medicine");
            System.out.println("4. Calculate Charges or Salary");
            System.out.println("5. Exit");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1: // Display Records
                    System.out.println("\n--- Patient Records ---");
                    for (Patient patient : patients) {
                        System.out.println("ID: " + patient.personId + ", Name: " + patient.name + ", Ailment: " + patient.ailmentType +
                                           ", Insured: " + patient.isInsured + ", Medicine: " + patient.medication + ", Qty: " + patient.quantity);
                    }
                    System.out.println("\n--- Doctor Records ---");
                    for (Doctor doctor : doctors) {
                        System.out.println("ID: " + doctor.personId + ", Name: " + doctor.name + ", Specialization: " + doctor.specialization +
                                           ", Patients Handled: " + doctor.patientsAssigned);
                    }
                    System.out.println("\n--- Medicine Stock ---");
                    for (Medicine medicine : medicines) {
                        medicine.displayStock();
                    }
                    break;

                case 2: // Add a New Person
                    System.out.println("Enter Person Type (1 for Patient, 2 for Doctor): ");
                    int personType = scanner.nextInt();
                    System.out.println("Enter Person ID and Name: ");
                    int personId = scanner.nextInt();
                    String name = scanner.next();

                    if (personType == 1) { // Patient
                        System.out.println("Enter Ailment, Insurance Status (true/false), Medicine, Quantity: ");
                        String ailmentType = scanner.next();
                        boolean isInsured = scanner.nextBoolean();
                        String medication = scanner.next();
                        int quantity = scanner.nextInt();
                        Patient newPatient = new Patient(personId, name, ailmentType, isInsured, medication, quantity);
                        // Add to array (in this case, just printing since we are not using dynamic collections like ArrayList)
                        System.out.println("New Patient added: " + newPatient.name);
                    } else if (personType == 2) { // Doctor
                        System.out.println("Enter Specialization and Patients Assigned: ");
                        String specialization = scanner.next();
                        int patientsAssigned = scanner.nextInt();
                        Doctor newDoctor = new Doctor(personId, name, specialization, patientsAssigned);
                        // Add to array (in this case, just printing since we are not using dynamic collections like ArrayList)
                        System.out.println("New Doctor added: " + newDoctor.name);
                    }
                    break;

                case 3: // Prescribe Medicine
                    System.out.println("Enter Patient ID, Medicine Name, and Quantity: ");
                    int patientIdToPrescribe = scanner.nextInt();
                    String medName = scanner.next();
                    int qty = scanner.nextInt();
                    for (Patient patient : patients) {
                        if (patient.personId == patientIdToPrescribe) {
                            try {
                                patient.prescribeMedicine(medName, qty, medicines);
                            } catch (OutOfStockException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                    }
                    break;

                case 4: // Calculate Charges or Salary
                    System.out.println("Enter 1 for Patient Charges, 2 for Doctor Salary: ");
                    int type = scanner.nextInt();
                    if (type == 1) {
                        System.out.println("Enter Patient ID and Days Admitted: ");
                        int patientIdForCharge = scanner.nextInt();
                        int daysAdmitted = scanner.nextInt();
                        for (Patient patient : patients) {
                            if (patient.personId == patientIdForCharge) {
                                patient.calculateCharges(daysAdmitted);
                            }
                        }
                    } else if (type == 2) {
                        System.out.println("Enter Doctor ID and Days Worked: ");
                        int doctorIdForSalary = scanner.nextInt();
                        int daysWorked = scanner.nextInt();
                        for (Doctor doctor : doctors) {
                            if (doctor.personId == doctorIdForSalary) {
                                doctor.calculateSalary(daysWorked);
                            }
                        }
                    }
                    break;

                case 5: // Exit
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
