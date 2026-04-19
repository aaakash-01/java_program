package oops_with_java;

class Address {
    String name;
    long college_Id;
    int salary;

    void hod() {
        System.out.println(name);
        System.out.println(college_Id);

    }

    int hod1() {
        System.out.println("this is my salary " + salary);
        return salary;
    }
}

public class attributs {
    public static void main(String[] args) {
        Address sc = new Address();
//        setting attributes1
        sc.name = "Apsara";
        sc.college_Id = 2203600130008L;
        sc.salary = 12000;
        sc.hod();
        sc.hod1();
//        setting attributes2
        Address obj = new Address();
        obj.name = "akash";
        obj.college_Id = 2203600130009L;
        obj.salary = 5000;
        obj.hod();
        obj.hod1();


//        System.out.println(sc.name);
//        System.out.println(sc.college_Id);
    }
}
