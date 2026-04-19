import java.util.*;
public class multiple {
    public static int multiplication(int a , int b){
        return a*b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first no: ");
        int n1= sc.nextInt();
        System.out.println("Enter the Second no: ");
        int n2 =sc.nextInt();
        int result = multiplication(n1,n2);
        System.out.println("Multiplication is : = "+result);
        sc.close();
    }

}
