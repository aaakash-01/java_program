import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Addition is :");
        System.out.println(a + b);
        System.out.println("Subtraction is :");
        System.out.println(a - b);
        System.out.println("Multition is :");
        System.out.println(a * b);
        System.out.println("Division is :");
        System.out.println(a / b);
        System.out.println("Modulo is :");
        System.out.println(a % b);


    }
}
