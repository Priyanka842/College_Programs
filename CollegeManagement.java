import java.util.Scanner;

// Base class Person
class Person {
    public String name;
    public int age;

    // Default constructor
    public Person() {
    }

    // Parameterized constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to get details
    public void getDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Faculty class extending Person
class Faculty extends Person {
    public int empID;

    // Default constructor
    public Faculty() {
        super(); // Calls the default constructor of Person
    }

    // Parameterized constructor
    public Faculty(String name, int age, int empID) {
        super(name, age); // Calls the parameterized constructor of Person
        this.empID = empID;
    }

    // Overriding getDetails method
    @Override
    public void getDetails() {
        super.getDetails(); // Calls the getDetails method of Person
        System.out.println("Employee ID: " + empID);
    }

    // toString method
    public String toString() {
        return "Faculty Name: " + name + ", Employee ID: " + empID;
    }
}

// Student class extending Person
class Student extends Person {
    public int rollNo;
    public double cgpa;
    public Faculty facultyAdvisor;
    public String branch;
    public String collegeID;

    // Default constructor
    public Student() {
        super(); // Calls the default constructor of Person
    }

    // Parameterized constructor
    public Student(String name, int age, int rollNo, double cgpa, String branch, String collegeID, Faculty facultyAdvisor) {
        super(name, age); // Calls the parameterized constructor of Person
        this.rollNo = rollNo;
        this.cgpa = cgpa;
        this.branch = branch;
        this.collegeID = collegeID;
        this.facultyAdvisor = facultyAdvisor;
    }

    // Overriding getDetails method
    @Override
    public void getDetails() {
        super.getDetails(); // Calls the getDetails method of Person
        System.out.println("Roll No: " + rollNo);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Branch: " + branch);
        System.out.println("College ID: " + collegeID);
        System.out.println("Faculty Advisor: " + (facultyAdvisor != null ? facultyAdvisor.toString() : "None"));
    }

    public Faculty getAdvisor() {
        return facultyAdvisor;`609
    }
}

// Driver class with menu
public class CollegeManagement {
    // Fixed-size arrays to store Students, Faculty, and Persons
    static Student[] students = new Student[5];
    static Faculty[] faculties = new Faculty[2];
    static Person[] persons = new Person[7];
    static int studentCount = 0;
    static int facultyCount = 0;
    static int personCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nMenu:");
            System.out.println("1) Add Student");
            System.out.println("2) Delete Student");
            System.out.println("3) Add Faculty");
            System.out.println("4) Delete Faculty");
            System.out.println("5) Add Person");
            System.out.println("6) Delete Person");
            System.out.println("7) Get Student Details");
            System.out.println("8) Get Advisor Details");
            System.out.println("9) Get Person Details");
            System.out.println("0) Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    deleteStudent(sc);
                    break;
                case 3:
                    addFaculty(sc);
                    break;
                case 4:
                    deleteFaculty(sc);
                    break;
                case 5:
                    addPerson(sc);
                    break;
                case 6:
                    deletePerson(sc);
                    break;
                case 7:
                    getStudentDetails(sc);
                    break;
                case 8:
                    getAdvisorDetails(sc);
                    break;
                case 9:
                    getPersonDetails(sc);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void addStudent(Scanner sc) {
        if (studentCount >= 5) {
            System.out.println("Cannot add more students. Maximum capacity reached.");
            return;
        }

        System.out.print("Enter student name: ");
        sc.nextLine();  // Consume newline
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();
        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();
        sc.nextLine();  // Consume newline
        System.out.print("Enter branch: ");
        String branch = sc.nextLine();
        System.out.print("Enter college ID: ");
        String collegeID = sc.nextLine();

        Faculty advisor = null;
        if (facultyCount > 0) {
            System.out.println("Assigning a faculty advisor...");
            for (int i = 0; i < facultyCount; i++) {
                System.out.println((i + 1) + ") " + faculties[i].toString());
            }
            System.out.print("Choose an advisor by number: ");
            int advisorIndex = sc.nextInt();
            advisor = faculties[advisorIndex - 1];
        }

        students[studentCount] = new Student(name, age, rollNo, cgpa, branch, collegeID, advisor);
        persons[personCount] = students[studentCount];
        studentCount++;
        personCount++;
        System.out.println("Student added successfully.");
    }

    private static void deleteStudent(Scanner sc) {
        if (studentCount == 0) {
            System.out.println("No students to delete.");
            return;
        }

        System.out.println("Choose a student to delete:");
        for (int i = 0; i < studentCount; i++) {
            System.out.println((i + 1) + ") " + students[i].name);
        }

        int studentIndex = sc.nextInt();
        for (int i = studentIndex - 1; i < studentCount - 1; i++) {
            students[i] = students[i + 1];
        }
        studentCount--;
        System.out.println("Student deleted successfully.");
    }

    private static void addFaculty(Scanner sc) {
        if (facultyCount >= 2) {
            System.out.println("Cannot add more faculty. Maximum capacity reached.");
            return;
        }

        System.out.print("Enter faculty name: ");
        sc.nextLine();  // Consume newline
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter employee ID: ");
        int empID = sc.nextInt();

        faculties[facultyCount] = new Faculty(name, age, empID);
        persons[personCount] = faculties[facultyCount];
        facultyCount++;
        personCount++;
        System.out.println("Faculty added successfully.");
    }

    private static void deleteFaculty(Scanner sc) {
        if (facultyCount == 0) {
            System.out.println("No faculties to delete.");
            return;
        }

        System.out.println("Choose a faculty to delete:");
        for (int i = 0; i < facultyCount; i++) {
            System.out.println((i + 1) + ") " + faculties[i].name);
        }

        int facultyIndex = sc.nextInt();
        Faculty facultyToDelete = faculties[facultyIndex - 1];

        // Set faculty advisor to null for students who had this faculty as their advisor
        for (int i = 0; i < studentCount; i++) {
            if (students[i].facultyAdvisor == facultyToDelete) {
                students[i].facultyAdvisor = null;
            }
        }

        // Shift the faculties array to remove the deleted faculty
        for (int i = facultyIndex - 1; i < facultyCount - 1; i++) {
            faculties[i] = faculties[i + 1];
        }
        facultyCount--;

        System.out.println("Faculty deleted successfully.");
    }

    private static void addPerson(Scanner sc) {
        if (personCount >= 7) {
            System.out.println("Cannot add more persons. Maximum capacity reached.");
            return;
        }

        System.out.print("Enter person name: ");
        sc.nextLine();  // Consume newline
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        persons[personCount] = new Person(name, age);
        personCount++;
        System.out.println("Person added successfully.");
    }

    private static void deletePerson(Scanner sc) {
        if (personCount == 0) {
            System.out.println("No persons to delete.");
            return;
        }

        System.out.println("Choose a person to delete:");
        for (int i = 0; i < personCount; i++) {
            System.out.println((i + 1) + ") " + persons[i].name);
        }

        int personIndex = sc.nextInt();
        for (int i = personIndex - 1; i < personCount - 1; i++) {
            persons[i] = persons[i + 1];
        }
        personCount--;
        System.out.println("Person deleted successfully.");
    }

    private static void getStudentDetails(Scanner sc) {
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("Choose a student to get details:");
        for (int i = 0; i < studentCount; i++) {
            System.out.println((i + 1) + ") " + students[i].name);
        }

        int studentIndex = sc.nextInt();
        students[studentIndex - 1].getDetails();
    }

    private static void getAdvisorDetails(Scanner sc) {
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("Choose a student to get advisor details:");
        for (int i = 0; i < studentCount; i++) {
            System.out.println((i + 1) + ") " + students[i].name);
        }

        int studentIndex = sc.nextInt();
        Faculty advisor = students[studentIndex - 1].getAdvisor();
        if (advisor != null) {
            advisor.getDetails();
        } else {
            System.out.println("No advisor assigned.");
        }
    }

    private static void getPersonDetails(Scanner sc) {
        if (personCount == 0) {
            System.out.println("No persons available.");
            return;
        }

        System.out.println("Choose a person to get details:");
        for (int i = 0; i < personCount; i++) {
            System.out.println((i + 1) + ") " + persons[i].name);
        }

        int personIndex = sc.nextInt();
        persons[personIndex - 1].getDetails();
    }
}
