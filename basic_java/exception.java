public class exception {
    public static void main(String[] args) {
        try {
            // code that may generate an exception
            int divideByZero = 5 / 0;
            System.out.println("Rest of code in try block");
        } catch (ArithmeticException e) {
            // code to handle the ArithmeticException
            System.out.println("ArithmeticException => " + e.getMessage());
        } finally {
            // code to be executed regardless of an exception occurred or not
            System.out.println("This is the finally block");
        }
    }
}


