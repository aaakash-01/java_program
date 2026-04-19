package oops_with_java;

@FunctionalInterface
interface MyFunctionalInterface {
    void performAction();
}

    public class t1 {
        public static void main(String[] args) {
            // Using an anonymous class
            MyFunctionalInterface anonymousClass = new MyFunctionalInterface() {
                @Override
                public void performAction() {
                    System.out.println("Action performed using anonymous class.");
                }
            };
            anonymousClass.performAction();

            // Using a lambda expression
            MyFunctionalInterface lambdaExpression = () -> System.out.println("Action performed using lambda expression.");
            lambdaExpression.performAction();
        }
    }


