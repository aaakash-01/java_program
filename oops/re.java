package oops;


public record re(int x , String s) {
    public static void main(String[] args) {
        re sc = new re(12,"aksks");
        System.out.println(sc.x());
    }


}
