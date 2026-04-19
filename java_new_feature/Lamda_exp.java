package new_feature_java;

interface A1{
    public void prints();
}
interface B1{
    public int sum(int a,int b);
}
public class Lamda_exp {
    public static void main(String[] args) {
        A1 sc = ()-> System.out.println("hello");
        B1 sc2 = (a,b)->a+b;
    }

}
