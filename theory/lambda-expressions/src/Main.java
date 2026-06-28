import logic.ICourier;

public class Main {
    public static void main(String[] args) {


//        ICourier sayHello = new ICourier() {
//            @Override
//            public void greet(String name, int age) {
//                System.out.println("Hello " + name + " lambda expression");
//                System.out.println("Your age is: " + age);
//
//            }
//        };

        ICourier sayHello = (name, age) -> {
            System.out.println("Hello " + name + " lambda expression");
            System.out.println("Your age is: " + age);
        };

        sayHello.greet("Carlos", 28);
    }
}