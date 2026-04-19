package unit_4_CollectionFramework;
import java.util.*;
import java.util.ArrayList;

public class Collection1 {
    public static void main(String[] args) {
        Collection<Integer> c = new ArrayList<>();
        c.add(12);// add the element in arrayList
        c.add(3);
        c.add(4);
        c.add(6);
        c.add(13);
        c.remove(14);
//        show the element
        System.out.println(c);

//        Iterate the element of ArrayList
        Iterator<Integer> I  = c.iterator();
        while (I.hasNext())
        {
            System.out.println(I.next());
        }

//        using contains() method
        System.out.println(c.contains(14));

//        using remove() method
         c.remove(14);
        System.out.println(c);

//        using size() method
        System.out.println(c.size());

//        converting into Arrays
Object[] array = c.toArray();
        System.out.println(Arrays.toString(array));

//        iterate Arrays elements using for each method
for(Object s: array){
    System.out.println(s);
}
// cleaning the collection using clear() method
//     c.clear();


// create a new collection
        Collection<Integer> c1 = new ArrayList<>(c);
        c1.add(16);
        System.out.println(c1);
        c1.removeAll(c);
        System.out.println(c1);
        List<Integer> l = Arrays.asList(1,2,3,4,5,6,7);
        c.addAll(l);
        System.out.println(c);
    }
}
