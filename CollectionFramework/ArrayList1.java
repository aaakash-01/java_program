package unit_4_CollectionFramework;

import java.util.ArrayList;
import java.util.List;

public class ArrayList1 {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(4);
        l.add(6);
        l.add(7);
        l.add(3,45);
        System.out.println(l);
        System.out.println(l.indexOf(2));
List<Integer> s = l.subList(0,5);
        System.out.println(s);
    }
}
