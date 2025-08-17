//input two sorted arrays in java and merge  the result in a sorted order
import java.util.Scanner;

public class MergeSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the size of the first array:");
        int n = sc.nextInt();
        int[] a  = new int[n];
        System.out.println("Enter the elements of the first sorted array:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        System.out.println("Enter the size of the second array:");
        int m = sc.nextInt();
        int[] b = new int[m];
        System.out.println("Enter the elements of the second sorted array:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        
        int[] c = new int[n + m];
        int i = 0, j = 0, k = 0;
        
        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                c[k++] = a[i++];
            } else {
                c[k++] = b[j++];
            }
        }
        
        while (i < n) {
            c[k++] = a[i++];
        }
        
        while (j < m) {
            c[k++] = b[j++];
        }
        
        System.out.println("Merged sorted array:");
        for (int element : c) {
        System.out.print(element + " ");
	}
    }
}
