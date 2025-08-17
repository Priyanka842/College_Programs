import java.util.Scanner;

class Faculty {
    String name;
    int empID;

    public Faculty(String name, int empID) {
        this.name = name;
        this.empID = empID;
    }

    
    @Override
    public String toString() {
        return "Faculty Name: " + name + ", empID: " + empID;
    }
}

class Student {
    String name;
    int rollNo;
    double cgpa;
    Faculty facultyAdvisor;
    String branch;
    String collegeID;

    
    public Student(String name, int rollNo, double cgpa, Faculty facultyAdvisor, String branch, String collegeID) {
        this.name = name;
        this.rollNo = rollNo;
        this.cgpa = cgpa;
        this.facultyAdvisor = facultyAdvisor;
        this.branch = branch;
        this.collegeID = collegeID;
    }

    // Copy Constructor (Shallow Copy),shared reference
    public Student(Student other) {
        this.name = other.name;
        this.rollNo = other.rollNo;
        this.cgpa = other.cgpa;
        this.facultyAdvisor = other.facultyAdvisor; 
        this.branch = other.branch;
        this.collegeID = other.collegeID;
    }

    
    @Override
    public String toString() {
        return "Student Name: " + name + ", Roll No: " + rollNo + ", CGPA: " + cgpa
                + ", Faculty Advisor: [" + facultyAdvisor + "], Branch: " + branch
                + ", College ID: " + collegeID;
    }
}

public class ShallowCopyDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Faculty Name: ");
        String facultyName = scanner.nextLine();
        System.out.print("Enter Faculty empID: ");
        int facultyEmpID = scanner.nextInt();
        scanner.nextLine();  

        Faculty advisor = new Faculty(facultyName, facultyEmpID);

        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine();
        System.out.print("Enter Roll No: ");
        int rollNo = scanner.nextInt();
        System.out.print("Enter CGPA: ");
        double cgpa = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter Branch: ");
        String branch = scanner.nextLine();
        System.out.print("Enter College ID: ");
        String collegeID = scanner.nextLine();

        Student student1 = new Student(studentName, rollNo, cgpa, advisor, branch, collegeID);

        System.out.println("\nOriginal Student Details:");
        System.out.println(student1);

        Student shallowCopy = new Student(student1);

        System.out.println("\nModifying Faculty Advisor in Original Student...");
        System.out.print("Enter New Faculty Name: ");
        advisor.name = scanner.nextLine(); // Change name
        System.out.print("Enter New Faculty empID: ");
        advisor.empID = scanner.nextInt();  // Change empID

        // Displaying the shallow copied student details to see if the changes in advisor reflect
        System.out.println("\nShallow Copy After Changing Faculty Advisor in Original:");
        System.out.println(shallowCopy);
        
        scanner.close();
    }
}
