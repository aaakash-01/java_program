import java.util.Scanner;

public class average {
    public static float cal() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        return (a + b + c) / 2.0f;
    }

    public static void main(String[] args) {
        float result = cal();
        System.out.println(result);

    }
}
