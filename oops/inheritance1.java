package oops_with_java;

class Base{
    public int getX() {
        System.out.println("I am in base class ");
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }


    public int x =134;

}
class Derive extends Base{
    public int y = 12;

    public int getY() {

        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
public class inheritance1 {
    public static void main(String[] args) {
        Base sc1 = new Base();
         sc1.setX(12);
        System.out.println(sc1.getX());
        Derive sc2 = new Derive();
        sc2.setX(13);
        sc2.setY(23);
        System.out.println(sc2.getX());
        System.out.println(sc2.getY());
    }
}
