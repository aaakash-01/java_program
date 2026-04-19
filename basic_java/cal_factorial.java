package basic_java;

import java.util.Scanner;

public class cal_factorial {
    static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else
            return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the no. jiska factorial find karna hoo. ");
        int n = sc.nextInt();
        int result = factorial(n);
        System.out.println(result);

    }
}



