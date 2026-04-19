package oops_with_java;
interface Sayable{
    void say();

    }
public class Method_Refrence {
    public static void saySomething(){
        System.out.println("Hello , this is static method");

    }
    public static void  say1(){
        System.out.println("hello , this is instance method");
    }
    public static void main(String[] args) {
//        Referring static method
        Sayable sc = Method_Refrence::saySomething;
//        Calling interface method
        sc.say();
        Sayable sc1 = Method_Refrence::say1;
        sc1.say();
      }
}
