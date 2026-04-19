package CWA_oops_java;

class MyThread extends Thread {
    @Override

    public void run() {
        System.out.println("Hii, Apsara " + Thread.currentThread().getName());
        System.out.println("Hii, Akash " + Thread.currentThread().getPriority());
    }
}
public class priorityThread {
    public static void main(String[] args) {
        MyThread t1= new MyThread();
        MyThread t2 =new MyThread();
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2. start();
    }
}
