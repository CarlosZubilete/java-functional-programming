import logic.IOperator;


public class Main {
    public static void main(String[] args) {

        // anonymous class
        IOperator add = new IOperator() {
            @Override
            public int operation(int first_number, int second_number) {
                return first_number + second_number;
            }
        };

        System.out.println("Anonymous: " + add.operation(5, 51));

        // Lambda expression:
        IOperator subtraction = (value_one, value_two) -> value_one > value_two
            ? value_one - value_two
            : value_two - value_one;

        System.out.println("Lambda 1: " + subtraction.operation(5, 51));
        System.out.println("Lambda 2: " + subtraction.operation(60, 40));

    }

}

/*
 *  Anonymous class:
 * - You need to write a lot of code.
 * - You need to write a los of methods
 * - You need to invoke super() or this
 * */

/*
 *  Lambda expression:
 * */