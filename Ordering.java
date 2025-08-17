import java.util.*;

class Student {
    String name;
    int roll;
    String birthyear;

    public Student(String name, int roll, String birthyear) {
        this.name = name;
        this.roll = roll;
        this.birthyear = birthyear;
    }

    public String getFirstName() {
        return name.split(" ")[0];
    }

    // Method to split and return the title (second part)
    public String getTitle() {
        String[] parts = name.split(" ");
        return parts.length > 1 ? parts[1] : ""; 
    }

    public String toString() {
        return "Name: " + name + ", Roll: " + roll + ", Birthyear: " + birthyear;
    }

  
    public static void sortByFirstName(List<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).getFirstName().compareTo(students.get(j).getFirstName()) > 0) {
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }

    public static void sortByTitle(List<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).getTitle().compareTo(students.get(j).getTitle()) > 0) {
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }

       public static void sortByRollNumberReverse(List<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).roll < students.get(j).roll) {
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }

   
    public static void sortByBirthYear(List<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).birthyear.compareTo(students.get(j).birthyear) > 0) {
                   
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }
}

public class  Ordering{
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ram Shaw", 5, "2002"));
        students.add(new Student("Jane Smith", 2, "2001"));
        students.add(new Student("Millie Brown", 3, "2003"));
        students.add(new Student("Emily Kootharpalli", 4, "2000"));
        students.add(new Student("Xavier Johnson", 1, "1999"));

        // Sort by first name
        System.out.println("Sorting by first name:");
        Student.sortByFirstName(students);
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }

        // Sort by title
        System.out.println("\nSorting by title:");
        Student.sortByTitle(students);
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }

        // Sort by roll number in reverse order
        System.out.println("\nSorting by roll number (reverse order):");
        Student.sortByRollNumberReverse(students);
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }

        // Sort by birthyear in ascending order
        System.out.println("\nSorting by birthyear:");
        Student.sortByBirthYear(students);
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }
    }
}
