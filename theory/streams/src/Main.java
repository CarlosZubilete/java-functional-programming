import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


public class Main {

    private static List<String> namesList() {
        return Arrays.asList(
            "Carlos", "Mariano", "Josefina", "Sofia", "Candela", "Franco", "Tomas",
            "Oscar", "Lucia", "Pablo", "Mariano", "Lucia", "Joel", "Santiago");
    }

    public static void main(String[] args) {

        // Stream<T>
        List<String> names = namesList();
        var continents = Arrays.asList("America", "Europe",
            "Asia", "Oceania",
            "Antarctica", "Africa");

        var resultContinent = continents.stream().
            distinct()
            .filter(element -> element.startsWith("A")).
            count();

        System.out.println("Result: " + resultContinent);

        names.stream()
            .distinct()
            .filter(name -> name.toLowerCase().contains("u"))
            .forEach(System.out::println);

    }
}
/*
 * startsWith("character")
 * contains("character")
 */

/*
 * distinct -> delete repeat elements
 * skip (int)
 * limit (int)
 * peek -> inspect each element of the array.
 * */

/*
* dropWhile -> take an element while the condition is false.
                - TRUE BROKE THE CONDITION.
                - keep the execution
* takeWhile -> take an element while the conditions is true.
                - FALSE BROKE THE CONDITION,
                - return the function.
*/

/*
 * sorted -> natural : A - Z | menor a mayor
 */

// =======================================================
// =======================================================

/*
//        names.stream()
//            // .forEach(System.out::println);
//            .distinct()
//            .filter(name -> name.length() < 6)
//            .forEach(name -> System.out.println("Name: " + name));

//        continents.stream()
//            .filter(continent -> continent.startsWith("A"))
//            .map(continent -> continent.toUpperCase())
//            .forEach(System.out::println);

//        continents.stream()
//            .peek(str -> System.out.println(str + " + Peek"))
//            .limit(4)
//            .forEach(System.out::println);

//        continents.stream()
//            // .sorted()
//            // .dropWhile(str -> str.startsWith("A"))
//            .takeWhile(str -> str.startsWith("A"))
//            .forEach(System.out::println);
//
//        names.stream()
//            .sorted(Comparator.comparingInt(String::length))
//            .forEach(System.out::println);
* */