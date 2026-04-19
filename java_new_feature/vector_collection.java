package java_new_feature;
import java.util.Vector;
public class vector_collection {
    public static void main(String[] args) {
        Vector<Integer> num = new Vector<>();
        num.add(4);
        num.add(4);
        num.add(4);
        num.add(4);
        num.setSize(12);
        num.add(5);
        System.out.println(num  );
        System.out.println(num.isEmpty());
        System.out.println(num.capacity());
        System.out.println(num.size( ));
        System.out.println(num.remove(5));
    }
}
