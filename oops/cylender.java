package oops_with_java;

class parameter {
    private int radios;
    private int height;

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getRadios() {
        return radios;
    }

    public void setRadios(int radios) {
        this.radios = radios;
    }
}

public class cylender {

    public static void main(String[] args) {
        parameter sc = new parameter();
        sc.setRadios(12);
        sc.setHeight(6);
        System.out.println(sc.getRadios());
        System.out.println(sc.getHeight());
        System.out.println("apsara");
    }
}
