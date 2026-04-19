package CWA_oops_java;

interface A2{
    int camera(int pix);
    private void greet(){
        System.out.println("hello, A2interface");
    }
    default void feature(){
        greet();
        System.out.println("hello , this is my feature");
    }
}
interface A1 extends A2{
    int x= 123;
    int sum(int a, int b);
    static void prints(){
        System.out.println("Hello, prints");
    }

    default void sky(){
        System.out.println("hello, Sky");
    }
}
class b1{
     b1(){
        System.out.println("hello, b");
    }
}
class AK  extends b1 implements A1  {
    @Override
    public int camera(int pix) {
        return  pix = 576;
    }

    @Override
    public int sum(int a, int b) {
        return a+b;
    }

    @Override
    public void sky() {
        A1.super.sky();
        System.out.println("hello, Ak");
    }
}
public class interface_1 {
    public static void main(String[] args) {
        AK sc = new AK();
        sc.sky();
       int result =  sc.sum(12,23);
        A1.prints();
        System.out.println(result);
        System.out.println(sc.x);
    }
}
