package basic_java;

public class pattern {
    static void pattern1(int n) {
        if (n > 0) {
            pattern1(n - 1);
            for (int i = 0; i < n; i++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

    }

    static void pattern2(int x) {
        for (int i = x; i > 0; i--) {
            for (int j = i; j > 0; j--) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        pattern1(5);
        pattern2(3);
    }

}
