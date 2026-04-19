package oops_with_java;

@FunctionalInterface
interface Converter {
    double convert(double input);

    // Default method
    default double convertAndPrint(double input) {
        double result = convert(input);
        System.out.println("Converted value: " + result);
        return result;
    }

    // Static method
    static double toCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}

    public class t2 {
        public static void main(String[] args) {
            Converter fahrenheitToCelsius = Converter::toCelsius;

            // Using default method
            fahrenheitToCelsius.convertAndPrint(98.6);

            // Using static method directly
            double celsius = Converter.toCelsius(212);
            System.out.println("Celsius: " + celsius);
        }

    }
