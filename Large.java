import java.util.Scanner;

class Large {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];  
        System.out.println("Enter the 10 numbers:");
        for (int i = 0; i < 10; i++) {
            a[i] = sc.nextInt(); 
        }
        
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        
        for (int i = 0; i < 10; i++) {
            if (a[i] > largest) {
                secondLargest = largest;
                largest = a[i];
            } else if (a[i] > secondLargest && a[i] != largest) {
                secondLargest = a[i];
            }
        }
        
        System.out.printf("Second Largest element is: %d", secondLargest);  
    }
}
