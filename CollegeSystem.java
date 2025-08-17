import java.util.Scanner;

class Faculty {
    public String name;
    public int empID;

    public Faculty(String name, int empID) {
        this.name = name;
        this.empID = empID;
    }

    public String toString() {
        return "Faculty Name: " + name + ", Employee ID: " + empID;
    }
}

class Student {
    public String name;
    public int rollNo;
    public double cgpa;
    public Faculty facultyAdvisor;
    public String branch;
    public static String collegeID;

    static {
        collegeID = "COL12345"; // Static block for initializing collegeID
    }

    public Student(String name, int rollNo, double cgpa, Faculty facultyAdvisor, String branch) {
        this.name = name;
        this.rollNo = rollNo;
        this.cgpa = cgpa;
        this.facultyAdvisor = facultyAdvisor;
        this.branch = branch;
    }

    public void updateStudentRecord(String name, double cgpa, Faculty facultyAdvisor, String branch) {
        this.name = name;
        this.cgpa = cgpa;
        this.facultyAdvisor = facultyAdvisor;
        this.branch = branch;
    }

    public void getStudentDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", CGPA: " + cgpa + ", Branch: " + branch);
        System.out.println("Faculty Advisor: " + facultyAdvisor);
    }

    public Faculty getAdvisor() {
        return facultyAdvisor;
    }

    public int getRollNo() {
        return rollNo;
    }

    public static String getCollegeID() {
        return collegeID;
    }
}

public class CollegeSystem {
    public static final int MAX_STUDENTS = 5;
    public static final int MAX_FACULTY = 2;
    public static Student[] students = new Student[MAX_STUDENTS];
    public static Faculty[] faculties = new Faculty[MAX_FACULTY];
    public static int studentCount = 0;
    public static int facultyCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Add Faculty");
            System.out.println("4. Delete Faculty");
            System.out.println("5. Update Student Record");
            System.out.println("6. Get Student Details");
            System.out.println("7. Get Advisor Details");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    deleteStudent(scanner);
                    break;
                case 3:
                    addFaculty(scanner);
                    break;
                case 4:
                    deleteFaculty(scanner);
                    break;
                case 5:
                    updateStudentRecord(scanner);
                    break;
                case 6:
                    getStudentDetails(scanner);
                    break;
                case 7:
                    getAdvisorDetails(scanner);
                    break;
                case 8:
                    System.out.println("Exiting...");
                    scanner.close();
                    return; // Exit the program
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void addStudent(Scanner scanner) {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Maximum number of students reached.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter roll number: ");
        int rollNo = scanner.nextInt();
        System.out.print("Enter CGPA: ");
        double cgpa = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("Enter branch: ");
        String branch = scanner.nextLine();

        if (facultyCount == 0) {
            System.out.println("Please add a faculty first.");
            return;
        }

        System.out.print("Enter faculty advisor index (0 to " + (facultyCount - 1) + "): ");
        int facultyIndex = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (facultyIndex >= 0 && facultyIndex < facultyCount) {
            // Insert student in sorted order by rollNo
            int i;
            for (i = studentCount - 1; i >= 0 && students[i].rollNo > rollNo; i--) {
                students[i + 1] = students[i];
            }
            students[i + 1] = new Student(name, rollNo, cgpa, faculties[facultyIndex], branch);
            studentCount++;
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Invalid faculty index.");
        }
    }

    public static void deleteStudent(Scanner scanner) {
        System.out.print("Enter roll number of student to delete: ");
        int rollNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < studentCount; i++) {
            if (students[i].rollNo == rollNo) {
                for (int j = i; j < studentCount - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[--studentCount] = null;
                System.out.println("Student deleted successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void addFaculty(Scanner scanner) {
        if (facultyCount >= MAX_FACULTY) {
            System.out.println("Maximum number of faculty reached.");
            return;
        }

        System.out.print("Enter faculty name: ");
        String name = scanner.nextLine();
        System.out.print("Enter employee ID: ");
        int empID = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        faculties[facultyCount++] = new Faculty(name, empID);
        System.out.println("Faculty added successfully.");
    }

    public static void deleteFaculty(Scanner scanner) {
        System.out.print("Enter employee ID of faculty to delete: ");
        int empID = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < facultyCount; i++) {
            if (faculties[i].empID == empID) {
                for (int j = i; j < facultyCount - 1; j++) {
                    faculties[j] = faculties[j + 1];
                }
                faculties[--facultyCount] = null;
                System.out.println("Faculty deleted successfully.");
                
                // Update students with the deleted faculty advisor to null
                for (int k = 0; k < studentCount; k++) {
                    if (students[k].facultyAdvisor != null && students[k].facultyAdvisor.empID == empID) {
                        students[k].facultyAdvisor = null;
                    }
                }
                return;
            }
        }
        System.out.println("Faculty not found.");
    }

    public static void updateStudentRecord(Scanner scanner) {
        System.out.print("Enter roll number of student to update: ");
        int rollNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Student student = null;
        for (Student s : students) {
            if (s != null && s.rollNo == rollNo) {
                student = s;
                break;
            }
        }

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("What do you want to update?");
        System.out.println("1. Name");
        System.out.println("2. CGPA");
        System.out.println("3. Branch");
        System.out.println("4. Faculty Advisor");
        System.out.print("Enter your choice: ");
        int updateChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (updateChoice) {
            case 1:
                System.out.print("Enter new name: ");
                String name = scanner.nextLine();
                student.name = name;
                System.out.println("Name updated successfully.");
                break;
            case 2:
                System.out.print("Enter new CGPA: ");
                double cgpa = scanner.nextDouble();
                student.cgpa = cgpa;
                System.out.println("CGPA updated successfully.");
                break;
            case 3:
                System.out.print("Enter new branch: ");
                String branch = scanner.nextLine();
                student.branch = branch;
                System.out.println("Branch updated successfully.");
                break;
            case 4:
                if (facultyCount == 0) {
                    System.out.println("No faculty available to assign.");
                    return;
                }
                System.out.print("Enter new faculty advisor index (0 to " + (facultyCount - 1) + "): ");
                int facultyIndex = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                if (facultyIndex >= 0 && facultyIndex < facultyCount) {
                    student.facultyAdvisor = faculties[facultyIndex];
                    System.out.println("Faculty advisor updated successfully.");
                } else {
                    System.out.println("Invalid faculty index.");
                }
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }

    public static void getStudentDetails(Scanner scanner) {
        System.out.print("Enter roll number of student: ");
        int rollNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (Student student : students) {
            if (student != null && student.rollNo == rollNo) {
                student.getStudentDetails();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void getAdvisorDetails(Scanner scanner) {
        System.out.print("Enter roll number of student: ");
        int rollNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (Student student : students) {
            if (student != null && student.rollNo == rollNo) {
                Faculty advisor = student.getAdvisor();
                if (advisor == null) {
                    System.out.println("No advisor assigned.");
                } else {
                    System.out.println(advisor);
                }
                return;
            }
        }
        System.out.println("Student not found.");
    }
}
