package oops_with_java;


import  java.util.Arrays;
import java.util.List;
//import java.util.stream.Collectors;


public class stream {
    public static void main(String[] args) {
        List<Integer> number = Arrays.asList(1,2,2,3,5,4,6,8,7,11,9,10);
        List<Integer> square_no = number.stream().map(x->x*x).toList();
        List<Integer> sqr_less_5 = square_no.stream().filter(x->x<25).toList();
        List<Integer> sort_number = number.stream().sorted().toList();
        List<Integer> unordered_number = number.stream().unordered().toList();
        List<Integer> no_duplicate = number.stream().distinct().toList();



        System.out.println("Square of the numbers = "+square_no);
        System.out.println("Square of the number is less than of 5  = "+sqr_less_5);
        System.out.println("Number is sorted order = "+sort_number);
        System.out.println("Number is unordered = "+unordered_number);
        System.out.println("Remove duplicate in number = "+no_duplicate);

    }
}
