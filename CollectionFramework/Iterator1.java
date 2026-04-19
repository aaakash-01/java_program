package unit_4_CollectionFramework;
import java.util.ArrayList;
import java.util.Iterator;
public class Iterator1 {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(12);
        l1.add(13);
        l1.add(2);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        System.out.println(l1);
        Iterator<Integer> I = l1.iterator();
        while (I.hasNext()){
            System.out.println(I.next());
        }
    }
}
