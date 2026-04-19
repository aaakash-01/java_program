package oops_with_java;

interface Area{

    void Circle(int r);
    void Square(int a);
}
interface Volume{
    void sphere(int r);
}
class User implements Area,Volume{
    @Override
    public void Circle(int r) {
       double result1= 2*Math.PI*r*r;
        System.out.println("Area of Circle is "+ result1);

    }

    @Override
    public void Square(int a) {
        int result2 =a*a;
        System.out.println("Area of Square is "+result2);

    }

    @Override
    public void sphere(int r) {
        double result3 = 4 * Math.PI * r * r * r;
        System.out.println("Volume of Sphere is " + result3);

    }
}



public class interfaces1{
    public static void main(String[] args) {
        User sc = new User();
        sc.Circle(12);
        sc.Square(4);
        sc.sphere(7);
    }
}