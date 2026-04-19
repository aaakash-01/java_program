import java.util.Scanner;

class condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("person is Adult:");

        } else {
            System.out.println("Not Adult:");
        }
    }
}
