import java.util.*;

class today {
    class Person {
        int age;

        Person(int age) {
            this.age = age;
        }

        void eat() {
            System.out.println("Person Eating");
        }

        void sleep() {
            System.out.println("Person Sleeping");
        }
    }

    interface Driver {
        int driveCar();
        int driveBike();
    }

    interface Singer {
        int riyaz();
        int sing();
    }

    class Employee extends Person implements Driver, Singer {

        Employee(int age) {
            super(age);
        }
        
        public int riyaz() {
            if (this.age < 20)
                return 69;
            else
                return 0;
        }

        public int sing() {
            if (this.age < 20)
                return 15;
            else
                return 0;
        }

        public int driveCar() {
            if (this.age < 40)
                return 10;
            else
                return 0;
        }

        public int driveBike() {
            if (this.age < 40)
                return 5;
            else
                return 0;
        }

        int officeWork() {
            if (this.age < 40)
                return 20;
            else
                return 10;
        }
    }

    public static void main(String[] args) {
        Employee emp = new today().new Employee(35);

        // a) Employee acting as a Driver
        Driver driverEmp = emp;
        System.out.println("Employee as Driver can drive car: " + driverEmp.driveCar());
        System.out.println("Employee as Driver can drive bike: " + driverEmp.driveBike());

        System.out.println("if try driver acting as singer: " + driverEmp.sing());

        // b) Employee acting as a Singer
        Singer singerEmp = emp;
        System.out.println("Employee as Singer can perform riyaz: " + singerEmp.riyaz());
        System.out.println("Employee as Singer can sing: " + singerEmp.sing());

        System.out.println("if try singer acting to drive: "+ singerEmp.drive());


        Scanner sc = new Scanner(System.in);
        //part 2
        Employee [] employees = new Employee[5];
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Enter employee age: " );
            int randomm = sc.nextInt();
            employees[i] = new today().new Employee(randomm);
        }

        int[] arr = new int[5];
        for (int i = 0; i<5; i++){
            arr[i] = employees[i].driveBike() + employees[i].driveCar() + employees[i].sing() + employees[i].officeWork();
        }

        //sort on basis of ifs
        for (int i = 0; i < arr.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex]; 
            arr[minIndex] = temp;

            //swap main as well
            Employee tempEmp = employees[i];
            employees[i] = employees[minIndex];
            employees[minIndex] = tempEmp;
        }

        //print both employee and ifs
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Employee " + (i+1) + ": " + employees[i].age + ", Drive Bike: " + employees[i].driveBike() + ", Drive Car: " + employees[i].driveCar() + ", Sing: " + employees[i].sing() + ", Office Work: " + employees[i].officeWork() + ", Total: " + arr[i]);
        }



    }
}