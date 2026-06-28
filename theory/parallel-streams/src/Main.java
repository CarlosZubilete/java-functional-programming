import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

//        int [] numbers = { 1 , 2 , 3 , 4 , 5 , 6 , 7 , 8 , 9 , 10 , 11 , 12 , 13 , 14 , 15 };

        final int length =  15;
        int[] numbers = new int[length];
        for (int i = 0 ; i < length; i++){
            numbers[i] = i+1;
        }


        // SEQUENTIAL
        long startTime = System.nanoTime();
        Arrays.stream(numbers)
            .forEach( n -> System.out.println("Sequential: " + n));
        long endTime = System.nanoTime();
        System.out.println("SEQUENTIAL TIME: " + (endTime-startTime) );


        // PARALLEL STREAM
        startTime = System.nanoTime();
        Arrays.stream(numbers)
            .parallel()
            .forEach( n -> System.out.println("PARALLEL STREAM: " + n));
        endTime = System.nanoTime();
        System.out.println("PARALLEL STREAM TIME: " + (endTime-startTime));

    }
}