package oops_with_java;

import java.util.Scanner;

public class method1 {
    public static void main(String[] args) {
        Scanner ak = new Scanner(System.in);
        System.out.println("This is a Calculator.");
        System.out.println("Enter the First value = ");
        float a = ak.nextFloat();
        System.out.println("Enter the second value = ");
        float b = ak.nextFloat();
        method sc = new method();
        String choose = " 1.add," +
                "  2.sub," +
                "  3.multiple," +
                "   4.divide," +
                "  5 .modulo";

        System.out.println(choose + "\t choose the no. 1, 2, 3, 4 or 5  " + "\tEnter the no. = ");
        int num = ak.nextInt();
        if (1 == num) {
            System.out.println("addition = " + sc.add(a, b));
        } else if (2 == num) {
            System.out.println("Subtraction = " + sc.sub(a, b));
        } else if (3 == num) {
            System.out.println("multiplication = " + sc.multiple(a, b));

        } else if (4 == num) {
            System.out.println("Division = " + sc.divide(a, b));

        } else if (5 == num) {
            System.out.println("modules = " + sc.modulo(a, b));
        } else
            System.out.println("Enter the correct no. 1, 2, 3, 4 or 5");
    }

}
