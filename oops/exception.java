package CWA_oops_java;
import java.util.Arrays;
import java.util.Scanner;
public class exception {
    public static void main(String[] args) throws NullPointerException {
        try {
            int[] arr = {1, 2, 3};
            Scanner sc=new Scanner(System.in);
            System.out.println("enter size of array");
            int size=sc.nextInt();
            if (size>3) {
                throw new ArrayIndexOutOfBoundsException("Index out of bounds");
            }
            arr[size]=25;
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}

