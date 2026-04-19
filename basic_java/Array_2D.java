class array2D {
    void multi_array() {
//        int [][] values = new int[3][3] ;
//        you can also define the 2D arrays
        int[][] values = {{2, 3, 4}, {5, 6, 7}};
        System.out.println(values[0][0]);
        System.out.println(values[0][1]);
        System.out.println(values[0][2]);
        System.out.println(values[1][0]);
        System.out.println(values[1][1]);
        System.out.println(values[1][2]);


// we can easily find the length of array .
        System.out.println("length of outer array  is = " + values.length);

        System.out.println("======================================================");

//        we are also use to loop in 2D Arrays likes for examples
        for (int i = 0; i < values.length; i++) {

            for (int j = 0; j < values[i].length; j++) {
                System.out.println(values[i][j]);
            }
        }
    }
}


public class Array_2D {
    public static void main(String[] args) {
        array2D sc = new array2D();
        sc.multi_array();
    }
}
