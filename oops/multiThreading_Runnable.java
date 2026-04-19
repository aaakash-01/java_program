package CWA_oops_java;

class T1 implements Runnable{
    @Override
    public void run() {
        System.out.println("thread is running! ");
        System.out.println("hello , Apsara'");

    }
}

class T2 implements Runnable{
    @Override
    public void run() {
        while (true) {
            System.out.println("thread 2 is running! ");
            System.out.println("hello , Akash");
        }
    }
}

class T3 implements Runnable{
    @Override
    public void run() {
        while (true) {
            System.out.println("thread 3 is running! ");
            System.out.println("hello , Apsara'");
        }
    }
}
public class multiThreading_Runnable {
    public static void main(String[] args) {
        T1 t1 = new T1();
        Thread t = new Thread(t1);
        t.start();

        T2 t2 = new T2();
        Thread th = new Thread(t2);
        th.start();

        T3 t3 = new T3();
        Thread thread = new Thread(t3);
        thread.start();

    }
}
