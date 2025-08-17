import java.util.Scanner;

class Grade {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks obtained by the user");
        int n = sc.nextInt();  // Corrected this line
        if (n >= 90)
            System.out.println("AA");
        else if (n >= 80 && n < 90)
            System.out.println("AB");
        else if (n >= 70 && n < 80)
            System.out.println("BB");
        else
            System.out.println("F");
    }
}
