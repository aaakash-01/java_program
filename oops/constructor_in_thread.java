package CWA_oops_java;

class MyThr extends Thread{
    public MyThr( String name){
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Hi Apsara , how are you !");
//        while (true){
//            System.out.println("I am a Thread!");
//        }
    }
}

public class constructor_in_thread {
    public static void main(String[] args) {
MyThr thr = new MyThr("Akash");
MyThr thr1 = new MyThr("Apsara");
thr.start();
thr1.start();
        System.out.println(thr.getName());
        System.out.println(thr.threadId());
        System.out.println(thr1.getName());
        System.out.println(thr1.threadId());
    }
}
