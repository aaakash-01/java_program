package oops_with_java;

import java.util.*;
interface A{
    float arithmatic(float x, float y);
}
public class interface1 {
    public static void main(String[] args) {
//        A sum = new A() {
//            @Override
//            public float arithmatic(float x, float y) {
//                return x + y;
//            }
//        };
//        A sub = new A() {
//            @Override
//            public float arithmatic(float x, float y) {
//                return x - y;
//            }
//        };
//        A mul = new A() {
//            @Override
//            public float arithmatic(float x, float y) {
//                return x * y;
//            }
//        };
//        A div = new A() {
//            @Override
//            public float arithmatic(float x, float y) {
//                return x / y;
//            }
//        };
//        We are also use to lambda expression like this=
        A sum = Float::sum;
//        or
//        A sum = (x,y)->x+y;
         A sub =  ( x,y)->x-y;
         A mul = (x,y)->x*y;
         A div = (x,y)-> x/y;



         
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first no. = ");
        float a = sc.nextFloat();

        System.out.println("Enter the second no. = ");
        float b  = sc.nextFloat();

        System.out.println("Addition of two no. is = "+sum.arithmatic(a,b));
        System.out.println("Subtraction of two no. is = "+sub.arithmatic(a,b));
        System.out.println("multiplication of two no. is = "+mul.arithmatic(a,b));
        System.out.println("Division of two no. is = "+div.arithmatic(a,b));
    }

}
