package oops;

interface A{
    void prints();
    }

    interface B{
    int sum(int a , int b);

    }

    class c implements A,B{
        @Override
        public void prints() {
            System.out.println("da.kds");

        }


        public void S() {
            System.out.println("wlak");
        }

        @Override
        public int sum(int a, int b) {
            return a+b;
        }
    }

public class Aks {
    public static void main(String[] args) {
        c sc = new c();
        sc.prints();
        System.out.println(sc.sum(12,34));
     }
}
