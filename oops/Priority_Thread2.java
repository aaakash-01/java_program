package CWA_oops_java;


class MyT extends Thread{
    public MyT(String name){
        super(name);
    }

    @Override
    public void run() {
        while (true){
            System.out.println("hello , motoo......."+ this.getName());
        }
    }
}
public class Priority_Thread2 {
    public static void main(String[] args) {
        MyT t1 = new MyT("Akash");
        MyT t2 = new MyT("Aku");
        MyT t3 = new MyT("Apsara");
        MyT t4 = new MyT("Anamika");
        MyT t5 = new MyT("Amit");
        MyT t6 = new MyT("Abhi");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);
        t4.setPriority(Thread.MIN_PRIORITY);
        t5.setPriority(Thread.MAX_PRIORITY);
        t6.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();

    }
}
