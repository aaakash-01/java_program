package oops_with_java;

class human{
    int r;
    void area() {
        System.out.println(" i  am abstract method");
    }
}
class child extends human{
    @Override
    void area() {
        double Area= Math.PI*r*r;
    }
}
public class abstraction1 {
    public static void main(String[] args) {
human sc =  new child();
    }
}
