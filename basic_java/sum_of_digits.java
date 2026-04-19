import java.util.Scanner;

public class sum_of_digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int orignal_n = n;
        int sum_of_dig9it = 0;

        while (n > 0) {
            sum_of_dig9it += n % 10;
            n = n / 10;


        }
        System.out.println("no. " + orignal_n + " is sum of digits is = " + sum_of_dig9it);
    }
}
