package java_new_feature;

 import java.util.LinkedList;
 import java.util.ArrayList;
public class linked_list_collection {
    public static void main(String[] args) {
        ArrayList<Integer> num1 = new ArrayList<>();
        num1.add(12);
        num1.add(13);
        num1.add(14);
        num1.add(15);
        num1.add(16);
        System.out.println(num1);
        System.out.println("to find index using indexOf =   "+ num1.indexOf(13));

        System.out.println("to find value of particular using get  =   "+ num1.get(4));


        LinkedList<Integer> num = new LinkedList<>();
        num.add(2);
        num.add(3);
        num.add(2,8);
        num.add(4);
        num.add(5);
        num.add(6);
        num.addAll(2,num1);
        System.out.println(num);
          for (Integer ak : num) {
            System.out.println(ak);
        }
        System.out.println(num);
    }
}
