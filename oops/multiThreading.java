package CWA_oops_java;

class MyThread1 extends Thread{
    @Override
    public void run(){
//        int i = 0 ;
        while (true){
            System.out.println("hello, Apsara");
            System.out.println("can you call akash");
//            i++;
        }
    }
}

class MyThread2 extends Thread {
    @Override
    public void run() {
//        int i = 0;
        while (true) {
            System.out.println("hello, Akash");
            System.out.println("can you talk to Apsara");
//            i++;
        }
    }
}

public class multiThreading {
    public static void main(String[] args) {
        MyThread1 t1 =new MyThread1();
        MyThread2 t2 = new MyThread2();
        t1.start();
        t2.start();
//        t1.stop();
    }
}
