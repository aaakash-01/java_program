package oops_with_java;

interface A {
    int getStringLength(String str);

}

interface cal {
    int sum(int... arr);
}

public class stringlen {
    public static void main(String[] args) {
        cal obj = new cal() {
            @Override
            public int sum(int... arr) {
                int add = 0;
                for (int a : arr) {
                    add += a;
                }
                return add;
            }
        };

        A sc = str -> str.length();


        System.out.println(obj.sum(1, 2, 3, 4, 5, 6, 7, 8, 9));
        int result = sc.getStringLength("apsara");
        System.out.println(result);
    }
}
