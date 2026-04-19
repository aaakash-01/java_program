import java.util.Scanner;

public class reverse_the_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int orignal_n = n;
        int reverse = 0;
        while (n > 0) {
            reverse = reverse * 10 + n % 10;
            n = n / 10;
        }
        System.out.println("Reverse of this no : " + orignal_n + " is = " + reverse);
    }
}
