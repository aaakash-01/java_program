package oops_with_java;

 class base{
      base() {
          System.out.println("base  constructor without parameter");
     }
     base(int x){
         System.out.println("with parameter base constructor"+x);
     }

 }
 class defer extends base{
     public defer() {
         System.out.println("without parameter defer constructor");
     }
     defer(int x, int y){
         super(x);
         System.out.println(" i am a defer with parameter"+y);
     }
 }
 class buffer extends defer{
     public buffer() {
         System.out.println("i am a buffer without parameter");
     }
     buffer(int x ,int y ,int z){
         super(x,y);
         System.out.println("i am a buffer with parameter"+z);
     }
 }

public class constructor_inheritance {
    public static void main(String[] args) {
        base sc1 = new base();
        System.out.println("---------------------");
//        defer sc = new defer(12,2);
        System.out.println("--------------------");
        buffer sc2 = new buffer( 1,2,3);


    }}


