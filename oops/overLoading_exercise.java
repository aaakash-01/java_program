package CWA_oops_java;

//  we've created two classes: Phone & SmartPhone.
//The Phone is the parent class and the SmartPhone is the child class.
//The method on() of the parent class is overridden inside the child class.
//Inside the main() method, we've created an object obj of the Smartphone() class
// by taking the reference of the Phone() class.
//When obj.on() will be executed, it will call the on() method of the SmartPhone() class
// because the reference variable obj is pointing towards the object of class SmartPhone().
class Phone{
    void on(){
        System.out.println(" phone is ringing !!!");
    }
}

class SmartPhone extends Phone{
    @Override
    void on() {
        super.on();
        System.out.println("SmartPhone is ringing !!!");
    }
}

public class overLoading_exercise {
    public static void main(String[] args) {
        Phone sp = new SmartPhone();
        sp.on();
    }
}
