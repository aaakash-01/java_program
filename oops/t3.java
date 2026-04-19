package oops_with_java;

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

    public class t3 {
        public static void main(String[] args) {
            // Using lambda expression for addition
            MathOperation addition = (a, b) -> a + b;
            System.out.println("Addition: " + operate(5, 3, addition));

            // Using lambda expression for subtraction
            MathOperation subtraction = (a, b) -> a - b;
            System.out.println("Subtraction: " + operate(5, 3, subtraction));
        }

        private static int operate(int a, int b, MathOperation operation) {
            return operation.operate(a, b);
        }
    }

