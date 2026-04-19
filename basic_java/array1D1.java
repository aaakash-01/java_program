class maximum2{
    void  array_Max(){
        int [] maxi= {1,3,6,8,4,9};
        int sum = 0;
        for (int i=0; i<maxi.length;i++){
            sum+=maxi[i];

        }
        System.out.println("sum of all array element is = "+ sum);
        System.out.println("-----------------------------------------------");
    }
}
class Array1{
    void demo_arrays(){
        int [] ages = new int[5];

        ages[0]= 1;
        ages[2]= 7;

        ages[1]= 5;
        ages[3]= 8;
        ages[4]= 4;

        System.out.println(ages[1]);
        System.out.println(ages[0]);
        System.out.println(ages[3]);
        System.out.println(ages[4]);

        System.out.println("---------------------------------------------------------------------------------");

//      We are simply using for loop to print ages

//for(int i = 0; i<5;i++) {
//        we are simply use to length keyword like
        for (int i=0;i<ages.length;i++){
    System.out.println(ages[i]);
}
        System .out.println("=============================================================================");

// we are use to for each loop

        for(int element : ages){
            System.out.println(element);
        }
    }
}


public class array1D1 {
    public static void main(String[] args) {
Array1 sc = new Array1();
sc.demo_arrays();
maximum2 obj = new maximum2();
obj.array_Max();

    }
}
