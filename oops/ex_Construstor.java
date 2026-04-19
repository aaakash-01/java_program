package oops_with_java;


    class Base2{
        Base2(){
            System.out.println("I am a constructor");
        }
        Base2(int x){
            System.out.println("I am an overloaded constructor with value of x as: " + x);
        }
    }

    class Derived2 extends Base2{
        Derived2(){
            //super(0);
            System.out.println("I am a derived class constructor");
        }
        Derived2(int x, int y){
            super(x);
            System.out.println("I am an overloaded constructor of Derived with value of y as: " + y);
        }
    }

    class ChildOfDerived extends  Derived2{
        ChildOfDerived(){
            System.out.println("I am a child of derived constructor");
        }
        ChildOfDerived(int x, int y, int z){
            super(x, y);
            System.out.println("I am an overloaded constructor of Derived with value of z as: " + z);
        }
    }
    public class ex_Construstor {
        public static  void main(String[] args) {
             Base2 b = new Base2();
             Derived2 d = new Derived2();
             Derived2 d1 = new Derived2(14, 9);
             ChildOfDerived cd = new ChildOfDerived();
            ChildOfDerived cd1 = new ChildOfDerived(12, 13, 15);
        }
    }


//class base{
//    base() {
//        System.out.println("base  constructor without parameter");
//    }
//    base(int x){
//        System.out.println("with parameter base constructor"+x);
//    }
//
//}
//class defer extends base{
//    public defer() {
//        System.out.println("without parameter defer constructor");
//    }
//    defer(int x, int y){
//        super(x);
//        System.out.println(" i am a defer with parameter"+y);
//    }
//}
//class buffer extends defer{
//    public buffer() {
//        System.out.println("i am a buffer without parameter");
//    }
//    buffer(int x ,int y ,int z){
//        super(x,y);
//        System.out.println("i am a buffer with parameter"+z);
//    }
//}
//
//public class ex_Construstor{
//    public static void main(String[] args) {
//        base sc1 = new base();
//        System.out.println("---------------------");
////        defer sc = new defer(12,2);
//        System.out.println("--------------------");
//        buffer sc2 = new buffer( 1,2,3);
//
//
//    }}