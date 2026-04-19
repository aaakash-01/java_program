package oops_with_java;


public class Over_loading {
    static void M1() {
        System.out.println("hii my name is aakash !");
    }

    static int M1(int a) {
        return a;

    }

    static int M1(int a, int b) {
        System.out.println("hii my name is aakash !");
        return a * b;
    }

    public static void main(String[] args) {
        M1();
        M1(12);
        M1(2, 3);     //this is method overloading M1
        System.out.println(M1(12));
    }

}
