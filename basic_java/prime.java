public class prime {
    public static void main(String[] args) {
        System.out.println("prime no. b/w 1 to 100 are = ");
        for (int i = 0; i <= 100; i++) {
            int counter = 0;
            for (int n = i; n >= 1; n--) {
                if (i % n == 0) {
                    counter += counter;
                }

            }
            if (counter == 2) {
                System.out.println(i);
            }

        }
    }
}
