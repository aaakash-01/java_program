import java.util.*;
 class aps{
public static int abc(int n1, int n2){
    return n1+n2;
}


 }

public class function {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();

        int num2 = sc.nextInt();
     int result=  aps.abc(num1,num2);
        System.out.println("Result = "+result);
    }
}
