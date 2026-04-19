package oops_with_java;

class main {
    private int age;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class to_access_private {
    public static void main(String[] args) {
        main sc = new main();
        sc.setName("apsara");
        sc.setAge(18);
        System.out.println(sc.getName());
        System.out.println(sc.getAge());
    }
}
