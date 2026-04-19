package java_new_feature;
import java.util.Iterator;
import java.util.ArrayList;
public class list_collection {
    public static void main(String[] args) {
                   ArrayList<String> list= new ArrayList<>();//Creating arraylist
                list.add("Mango");//Adding object in arraylist
                list.add("Apple");
                list.add("Banana");
                list.add("Grapes");
                //Printing the arraylist object
        Iterator<String> ak = list.iterator();
        while (ak.hasNext()){
            System.out.println(ak.next());
        }
                System.out.println(list);
            }
        }

