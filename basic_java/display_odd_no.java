package basic_java;

import java.util.Scanner;

public class display_odd_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Display all odd no. 1 to n ");
        System.out.println("Enter the no. n = ");
        int n = sc.nextInt();
        int sum = 0;
        System.out.println("All odd no. b/w 0 to " + n + " is : ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                sum += i;
                System.out.println(i);

            }
        }
        System.out.println("Sum of all odd no. b/w 1 to " + n + " is = " + sum);

    }
}
