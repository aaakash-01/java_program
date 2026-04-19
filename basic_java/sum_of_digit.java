package basic_java;

import java.util.Scanner;

public class sum_of_digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. ");
        int n = sc.nextInt();
        int orignal_n = n;
        int sum = 0;
        while (n > 0) {

            sum += n % 10;
            n /= 10;
        }
        System.out.println("Sum of digit of " + orignal_n + " is = " + sum);

    }
}
