package CWA_oops_java;

 abstract class A{

     abstract void Ak();
     void prints(){
         System.out.println("hello, prints");
     }
}

class B extends A{
     @Override
     public  void Ak(){
         System.out.println("hello, Ak ");

     }
}
public class Abstract_1 {
    public static void main(String[] args) {
B sc = new B();
sc.Ak();
sc.prints();
    }
}
