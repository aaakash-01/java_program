package java_new_feature;
import  java.util.Stack;
public class stack_collection {
    public static void main(String[] args) {
        Stack<Integer> num = new Stack<>();
        num.add(1);
        num.add(2);
        num.add(7);
        num.push(3);
        num.push(5);
        num.push(6);
        System.out.println(num.indexOf(5));


    }
}
