/*
encapsulation is defined as wrapping code and data together into a single unit .
do not access outside the class , and writing public method in class
and set variable are private .
we use set ()
and get () method
it is more defined getter and setter

 */

class person {
    private String Name;
    private int Age;
    private String Address;
    private float salary;

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int Age) {
        this.Age = Age;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }
}

public class encapsulation {
    public static void main(String[] args) {
        person sc = new person();
        sc.setName("akash");
        sc.setAge(19);
        sc.setAddress("Basti");
        sc.setSalary(20000.00f);

        System.out.println("Name : " + sc.getName());
        System.out.println("Age : " + sc.getAge());
        System.out.println("Address : " + sc.getAddress());
        System.out.println("Salary : " + sc.getSalary());

    }
}
