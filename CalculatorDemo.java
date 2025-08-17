import java.util.Scanner;

public class CalculatorDemo{
	public static int add(int a, int b){
		return a + b;
	}
	public static int add(int a, int b, int c){
		return a + b + c;
	}
	public static int add(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no. of argument you want to add: ");
		int n = sc.nextInt();
		int sum = 0;
		for(int i = 0; i < n; i++){
			System.out.println("Enter no.: ");
			int a1 = sc.nextInt();
			sum = sum + a1;
		}
		
		return sum;
	}
	
	public static void main(String [] args){
		System.out.println("Case 1: when no argument is passed to add");
		int result1 = add();
		System.out.println("Sum (user input) : " + result1);
		Scanner sc = new Scanner(System.in);
		System.out.println("Case 2: when two argument is passed to add");
		System.out.println("Enter two no.:");
		int a2 = sc.nextInt();
		int b2 = sc.nextInt();
		int result2 = add(a2,b2);
		System.out.println("Sum (two no.) : " + result2);
		System.out.println("Case 3: when three argument is passed to add");
		System.out.println("Enter three no.:");
		int a3 = sc.nextInt();
		int b3 = sc.nextInt();
		int c3 = sc.nextInt();
		int result3 = add(a3,b3,c3);
		System.out.println("Sum (three no.) : " + result3);
	}
}