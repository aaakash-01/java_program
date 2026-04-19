package new_feature_java;

@FunctionalInterface
interface A{
    public void prints();
}
@FunctionalInterface
interface B{
    public int sum(int a, int b);
}


public class functional_Interface {
    public static void main(String[] args) {
        A sc = new A() {
            @Override
            public void prints() {
                System.out.println("Hello Ak");
            }
        };

        B sc1= new B() {
            @Override
            public int sum(int a, int b) {
                return a+b;
            }
        };
        sc.prints();
        System.out.println(sc1.sum(12,12));
    }
}
