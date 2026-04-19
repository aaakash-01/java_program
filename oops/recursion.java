package oops_with_java;

import java.util.Scanner;

public class recursion {

    static int faboonic(int n) {
        if (n == 0 || n == 1) {
            return n;
        }

        return faboonic(n - 1) + faboonic(n - 2);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the term of series");
        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            System.out.println(faboonic(i));
        }
    }
}
