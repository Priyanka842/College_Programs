import java.util.Scanner;

class InvalidPINException extends Exception{
    public InvalidPINException(String message){
        super(message);
    }
}

class  InvalidRollNoException extends Exception{
    public InvalidRollNoException(String message){
        super(message);
    }
}

class InvalidEmployeeIDException extends Exception{
    public InvalidEmployeeIDException(String message){
        super(message);
    }
}

class InvalidEmailException extends Exception{
    public InvalidEmailException(String message){
        super(message);
    }
}


class Person{
    Scanner sc= new Scanner(System.in);
    String firstname;
    String lastname;
    String PAN;
    String addressPIN;

    public Person() throws InvalidPINException{
        System.out.print("Enter FirstName: ");
        this.firstname=sc.next();
        System.out.print("Enter LastName: ");
        this.lastname=sc.next();
        System.out.print("Enter PAN: ");
        this.PAN=sc.next();

        String PINCODE=null;
        while(addressPIN==null){
            try{
                System.out.print("Enter pincode: ");
                PINCODE=sc.next();
                if(validatePIN(PINCODE))
                    this.addressPIN=PINCODE;
            }
            catch(InvalidPINException e){
                System.out.println("Error: "+ e.getMessage());
            }
        }
    }

    private boolean validatePIN(String addressPIN) throws InvalidPINException{
        if(addressPIN.length()!=6||!isNumeric(addressPIN)){
            throw new InvalidPINException("Invalid PIN!! Must be a 6 digit Number");
        }
        return true;
    }

    static  boolean isNumeric(String number){
        for(int i=0;i<number.length();i++){
            if(!Character.isDigit(number.charAt(i))){
                return false;
            }
        }
        return true;
    }
}

class Student extends Person{
    String EmailID;
    String RollNo;

    public Student() throws InvalidPINException, InvalidEmailException, InvalidRollNoException{
        super();
        String EmailID=null;
        while(this.EmailID==null){
            try{
                System.out.print("Enter EmailID: ");
                EmailID=sc.next();
                if(validateEmailID(EmailID))
                    this.EmailID=EmailID;
            }
            catch(InvalidEmailException e){
                System.out.println("Error!: "+ e.getMessage());
            }
        }
        String RollNo=null;
        while(this.RollNo==null){
            try{
                System.out.print("Enter RollNo: ");
                RollNo=sc.next();
                if(validateRollNo(RollNo))
                    this.RollNo=RollNo;
            }
            catch(InvalidRollNoException e){
                System.out.println("Error!: "+ e.getMessage());
            }
        }
    }

    private boolean validateRollNo(String RollNo) throws InvalidRollNoException{
        if(RollNo.length()!=9||!RollNo.startsWith("stud")||!isNumeric(RollNo.substring(4))){
            throw new InvalidRollNoException("Roll number should start with the prefix “stud” followed by 5 digits");
        }
        return true;
    }

    private boolean validateEmailID(String EmailID) throws InvalidEmailException{
        int indexOflastat=EmailID.lastIndexOf("@");
        if(!(EmailID.endsWith(".com") || EmailID.endsWith(".ac.in"))||!containsSpecialChar(EmailID.substring(0,indexOflastat))){
            throw new InvalidEmailException("Email ID of a person should be alphanumeric, must contain @ followed by a domain name. Also,it must contain a special character (anyone from these {@, !, #, $, &,*}) in the first part before @");
        }
        return true;
    }

    private static boolean containsSpecialChar(String str){
        for(int i=0;i<str.length();i++){
            if("@!#$&*".indexOf(str.charAt(i))!=-1){
                return true;
            }
        }
        return false;
    }
}

class Employee extends Person{
    String EmailID;
    String EmployeeId;

    public Employee() throws InvalidEmailException, InvalidEmployeeIDException, InvalidPINException{
        super();
        String EmailID=null;
        while(this.EmailID==null){
            try{
                System.out.print("Enter EmailID: ");
                EmailID=sc.next();
                if(validateEmailID(EmailID))
                    this.EmailID=EmailID;
            }
            catch(InvalidEmailException e){
                System.out.println("Error!: "+ e.getMessage());
            }
        }
        while(this.EmployeeId==null){
            try{    
                System.out.print("Enter Employee ID: ");
                String EmployeeId=sc.next();
                if(validateEmployeeID(EmployeeId))
                    this.EmployeeId=EmployeeId; 
            }
            catch(InvalidEmployeeIDException e){
                System.out.println("Error!: "+ e.getMessage());
            }
        }
    }

    private boolean validateEmployeeID(String EmployeeId) throws InvalidEmployeeIDException{
        if(EmployeeId.length()!=6||!EmployeeId.startsWith("emp")||!isNumeric(EmployeeId.substring(3))){
            throw new InvalidEmployeeIDException("Employee id should start with prefix “emp” followed by 3 digits");
        }
        return true;
    }

    private boolean validateEmailID(String EmailID) throws InvalidEmailException{
        int indexOflastisat=EmailID.lastIndexOf("@");
        if(!(EmailID.endsWith(".com") || EmailID.endsWith(".ac.in"))||!containsSpecialChar(EmailID.substring(0,indexOflastisat))){
            throw new InvalidEmailException("Email ID of a person should be alphanumeric, must contain @ followed by a domain name. Also, it must contain a special character (anyone from these {@, !, #, $, &,*}) in the first part before @");
        }
        return true;
    }

    private static boolean containsSpecialChar(String str){
        for(int i=0;i<str.length();i++){
            if("@!#$&*".indexOf(str.charAt(i))!=-1){
                return true;
            }
        }
        return false;
    }
}


public class InformationSystem{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        try{
            System.out.println("Enter details of the student:\n");
            Student S=new Student();

            System.out.println("Enter details of the employee:\n");
            Employee E=new Employee();
        }
        catch(InvalidEmailException|InvalidEmployeeIDException|InvalidPINException|InvalidRollNoException e){
            System.out.println("Error(Main): "+ e.getMessage());
        }
    }
}