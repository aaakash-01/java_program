package oops_with_java;

/*
 Q1 : Create an abstract class pen with methods write () and refill () as abstract methods

  Q2 : Use the pen class from Q1 to create a concrete class fountain pen with additional method change Nib ()

Q3 : Create a class monkey with jump ( ) and bite ( ) methods

 Q4: Create a class human which inherits this monkey class
 and implements basic animal interface with eat ( ) and sleep methods

Q5 : Create a class telephone with ( ) , lift ( ) and disconnected ( ) methods as abstract methods

Q6:  create another class smart telephone and demonstrate polymorphism
     Q7:   demonstrate polymorphism using monkey  class from Q3
      Q8:   Create an interface TV_remote and use it to inherit another interface smart TV_remote
        Create a class TV which implements TV_remote interface from Q6
*/

abstract class  Pen{
    abstract void write();
    abstract void refill();
    }

    class fountain extends Pen{
        @Override
        void write() {
            System.out.println("I am write method");
        }

        @Override
        void refill() {
            System.out.println("i am Refill method");
        }

        void changeNib() {
            System.out.println("hello I AM a Nib ");
        }

    }
    class Monkey {
    void Jump(){
        System.out.println("Jump monkey ...........");
    }
    void Bit(){
        System.out.println("Bit Monkey...........");
        }
    }
    interface Animal{
    void Eat();
    void Sleep();

    }
    class Human extends Monkey implements Animal{
        @Override
        public void Eat() {
            System.out.println("Eat food..........");
        }

        @Override
        public void Sleep() {
            System.out.println("Sleep ..............");
        }
    }
    abstract class Telephone{
    abstract void with();
    abstract void lift();
    abstract void Disconnected();
    }
    class smartTelephone extends Telephone{
        @Override
        void with() {
            System.out.println("with ");
        }

        @Override
        void lift() {
            System.out.println("lift");
        }

        @Override
        void Disconnected() {
            System.out.println("Disconnected");
        }
    }
public class Exercise_2 {
    public static void main(String[] args) {

    }
}


//abstract class Pen{
//    abstract void write();
//    abstract void refill();
//}
//
//class FountainPen extends Pen{
//    void write(){
//        System.out.println("Write");
//    }
//    void refill(){
//        System.out.println("Refill");
//    }
//    void changeNib(){
//        System.out.println("Changing the nib");
//    }
//}
//class Monkey{
//    void jump(){
//        System.out.println("Jumping...");
//    }
//    void bite(){
//        System.out.println("Biting...");
//    }
//}
//
//interface BasicAnimal{
//    void eat();
//    void sleep();
//}
//
//class Human extends Monkey implements BasicAnimal{
//    void speak(){
//        System.out.println("Hello sir!");
//    }
//
//    @Override
//    public void eat() {
//        System.out.println("Eating");
//    }
//
//    @Override
//    public void sleep() {
//        System.out.println("Sleeping");
//    }
//}
//
//public class exercise {
//    public static void main(String[] args) {
//        // Q1 + Q2
//        FountainPen pen = new FountainPen();
//        pen.changeNib();
//
//        // Q3
//        Human harry = new Human();
//        harry.sleep();
//
//        // Q5
//        Monkey m1 = new Human();
//        m1.jump();
//        m1.bite();
//        // m1.speak(); --> Cannot use speak method because the reference is monkey which does not have speak method
//
//        BasicAnimal lovish = new Human();
//        // lovish.speak(); --> error
//        lovish.eat();
//        lovish.sleep();
//
//    }
//}
