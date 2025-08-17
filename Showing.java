import java.util.Arrays;

interface Driver {
    int driveCar();
    int driveBike();
}

interface Singer {
    int riyaz();  
    int sing();
}

class Person {
    int age;

    Person(int age) {
        this.age = age;
    }

    void eat() {
        System.out.println("Eating");
    }

    void sleep() {
        System.out.println("Sleeping");
    }
}

// Class Employee that inherits Person and implements Driver and Singer
class Employee extends Person implements Driver, Singer {
    Employee(int age) {
        super(age);
    }

    @Override
    public int driveCar() {
        return age < 40 ? 10 : 0;
    }

    @Override
    public int driveBike() {
        return age < 40 ? 5 : 0;
    }

    @Override
    public int riyaz() {
        System.out.println("Doing Riyaz ");
        return 0;
    }

    @Override
    public int sing() {
        return age < 20 ? 15 : 0;
    }

    // New method specific to Employee
    public int officeWork() {
        return age < 40 ? 20 : 10;
    }

    @Override
    void eat() {
        System.out.println("Employee eating");
    }

    @Override
    void sleep() {
        System.out.println("Employee sleeping");
    }
}

public class Showing {
    public static int calculateEIF(Employee e) {
        return e.driveCar() + e.driveBike() + e.sing() + e.officeWork();
    }
    public static void sort(Employee[] employees, int[] eifValues) {
        for (int i = 0; i < eifValues.length - 1; i++) {
            for (int j = 0; j < eifValues.length - i - 1; j++) {
                if (eifValues[j] > eifValues[j + 1]) {
           
                    int tempEIF = eifValues[j];
                    eifValues[j] = eifValues[j + 1];
                    eifValues[j + 1] = tempEIF;
                    Employee tempEmp = employees[j];
                    employees[j] = employees[j + 1];
                    employees[j + 1] = tempEmp;
                }
            }
        }
    }

    public static void main(String[] args) {
        // An Employee acting as a Driver (polymorphism)
        Driver driverEmployee = new Employee(30);
        System.out.println("Driver's driveCar: " + driverEmployee.driveCar());
        System.out.println("Driver's driveBike: " + driverEmployee.driveBike());

        System.out.println("---------");
        Singer singerEmployee = new Employee(18);
        System.out.println("Singer's riyaz: " + singerEmployee.riyaz());
        System.out.println("Singer's sing: " + singerEmployee.sing());

     
        Employee[] employees = new Employee[5];
        employees[0] = new Employee(30);
        employees[1] = new Employee(25);ss
        employees[2] = new Employee(45);
        employees[3] = new Employee(18);
        employees[4] = new Employee(35);

        int[] eifValues = new int[5];
        for (int i = 0; i < employees.length; i++) {
            eifValues[i] = calculateEIF(employees[i]);
        }
        System.out.println("EIF values before sorting:");
        System.out.println(Arrays.toString(eifValues));
        sort(employees, eifValues);
        System.out.println("EIF values after sorting:");
        System.out.println(Arrays.toString(eifValues));        
        System.out.println("Sorted Employees based on EIF:");
        for (Employee e : employees) {
            System.out.println("Employee age: " + e.age + ", EIF: " + calculateEIF(e));

        }
    }
}
