import java.util.Scanner;

public class series_question {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum_of_series = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0)
                sum_of_series -= i;
            else
                sum_of_series += i;
        }
        System.out.println("SUm of series is = " + sum_of_series);
    }
}
