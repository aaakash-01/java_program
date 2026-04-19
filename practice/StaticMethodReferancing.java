package practice;
interface A{
    void method(int a, int b);

}
class sky{
    public static  void display(int a,int b){
        System.out.println(a+b);
    }



}
public class StaticMethodReferancing {


    public static void main(String[] args) {
      A a  = sky::display;
        a.method(12,34);

    }




}

    
