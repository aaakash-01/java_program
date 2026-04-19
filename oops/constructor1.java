package oops_with_java;
class employee1{
    int age;
    String name;
    employee1(){// Default constructor has no parameter.
        age = 19;
        name="Apsara";
        System.out.println("her name is "+name);
        System.out.println("age is "+ age);
    }
    employee1(int ...arr){
        int sum =0 ;
        for (int a:arr) {
            sum += a;
        }
        System.out.println("the sum of "+ sum );
    }
}
public class constructor1 {
    public static void main(String[] args) {
        employee1 girl = new employee1();
        employee1 sum = new employee1(1,2,3,4,5,6,7,8,9,10);
    }
}