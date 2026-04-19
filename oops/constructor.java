package oops_with_java;

class employee {
    int age;
    String name;

    employee() {// Default constructor has no parameter.
        age = 19;
        name = "Apsara";
        System.out.println("her name is " + name);
        System.out.println("age is " + age);
    }

    employee(int... arr) {
        int sum = 0;
        for (int a : arr) {
            sum += a;
        }
        System.out.println("the sum of " + sum);
    }
}

public class constructor {
    public static void main(String[] args) {
        employee girl = new employee();
        employee sum = new employee(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    }
}