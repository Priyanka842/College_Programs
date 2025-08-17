import java.util.Scanner;

public class OddEvenCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of test cases: ");
        int n = sc.nextInt();

        System.out.println("Enter the number of elements in each test case: ");
        int[] testcasesize = new int[n];
        for (int i = 0; i < n; i++) {
            testcasesize[i] = sc.nextInt();
        }

        int[][] testcase = new int[n][];
        for (int i = 0; i < n; i++) {
            testcase[i] = new int[testcasesize[i]];
            System.out.println("Enter the elements of test case " + (i + 1) + ":");
            for (int j = 0; j < testcasesize[i]; j++) {
                testcase[i][j] = sc.nextInt();
            }
        }

        int totaleven = 0, totalodd = 0;

        for (int i = 0; i < n; i++) {
            int odd = 0;
            int even = 0;
            for (int j = 0; j < testcase[i].length; j++) {
                if (testcase[i][j] % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }
            totaleven += even;
            totalodd += odd;

            System.out.println("Test case " + (i + 1) + ": Odd count = " + odd + ", Even count = " + even);
        }

        System.out.println("Total Even count: " + totaleven + "\nTotal Odd count: " + totalodd);
    }
}
