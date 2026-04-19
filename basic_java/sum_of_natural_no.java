package basic_java;

import java.util.Scanner;

public class sum_of_natural_no {
    static int sum_Rec(int n) {
        if (n == 1) {
            return 1;


        }
        return n + sum_Rec(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(sum_Rec(n));
    }
}
