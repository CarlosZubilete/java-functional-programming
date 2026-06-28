import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Example one:
        List<String> names = List.of("Jose", "Mariano", "Sofia", "Pilar", "Jacinta",
            "Carlos", "Antonio", "Joel", "Carmen", "Oscar");

        // Collectors toList()
        List<String> nameContainsI = names.stream()
            .filter(name -> name.toLowerCase().contains("i"))
            .collect(Collectors.toList());
        // .toList();


        // Example two:
        List<String> languages = List.of("java", "javascript", "typescript", "go", "swift",
            "php", "javascript", "typescript", "java", "kotlin", "swift");

        // Collector toSet()
        Set<String> languagesNoRepeat = languages.stream()
            // .distinct()
            .map(String::toUpperCase)
            .collect(Collectors.toSet());


        // Example three:
        List<String> database = List.of("MySql", "SQLServer", "MongoDB", "MariaDM", "Oracle", "PostgreSQL");

        // Collectors joining
        String profileLinkedin = database.stream()
            .collect(Collectors.joining(" | "));
        // String.join(" | ", database);


        // Example four
        List<String> countries = List.of("Peru", "Argentine", "Mexico", "Brazil", "Chile", "Uruguay", "Venezuela",
            "Germany", "Italy", "French", "United States", "United Kingdom");

        // Collector counting
        Long countCountries = countries.stream()
            .filter(country -> country.length() > 5)
            //.count();
            .collect(Collectors.counting());


        // Example five:
        long seed = 345;
        final int length = 15;
        Random random = new Random(seed);
        Integer[] ages = new Integer[length];

        for (int i = 0; i < length; i++) {
            // ages= List.of( random.nextInt(25));
            ages[i] = random.nextInt(50);
        }

        List<Integer> agesList = List.of(ages);

        // Collectors partitionBy
        Map<Boolean, List<Integer>> partitioning = agesList.stream()
            .collect(Collectors.partitioningBy(
                age -> age <= 18
            ));


        agesList.stream().sorted().forEach(System.out::println);
        System.out.println(partitioning);
    }
}

/*
    COLLECTORS:

    .Collectors.toList() -> convert the list in another custom list
    .Collectors.toSet() -> convert the string list to a list type of set. ( it has 'distinct' and 'sorted' )
    .Collectors.joining() -> join the list with a character
    .Collectors.counting() ->
    .Collectors.partitioningBy() -> a boolean condition , it is going to 'separate' in two list.

* */