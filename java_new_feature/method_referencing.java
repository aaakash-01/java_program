package java_new_feature;

interface A{
    void hello();
}
class ref{


    public ref() {
        System.out.println("fks");
    }
}
public class method_referencing {
    public static void main(String[] args) {
      A a = ref::new;
     }
}
