package CWA_oops_java;

class superclass{
       void prints(){
        System.out.println("hello , prints,superClass");
    }
}
class subClass extends superclass{
    @Override
    void prints() {
     super.prints();
        System.out.println("hello , prints , subClass");
    }
}

public class methodOverloading_1 {
    public static void main(String[] args) {
//       superclass sc = new subClass();
        subClass sc  = new subClass();
        sc.prints();
    }
}
