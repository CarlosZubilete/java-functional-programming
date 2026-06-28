import model.Auto;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static List<Auto> autoList() {
        return Arrays.asList(
            new Auto("Amarok", "Volkswagen", 85000.0),
            new Auto("Corolla", "Toyota", 32000.0),
            new Auto("Civic", "Honda", 31500.0),
            new Auto("Mustang", "Ford", 56000.0),
            new Auto("Model 3", "Tesla", 45000.0),
            new Auto("911 Carrera", "Porsche", 120000.0),
            new Auto("Golf", "Volkswagen", 28000.0),
            new Auto("Hilux", "Toyota", 48000.0),
            new Auto("A4", "Audi", 42000.0),
            new Auto("Serie 3", "BMW", 44500.0),
            // Siguientes 5 ejemplos para completar los 15:
            new Auto("Cruze", "Chevrolet", 24000.0),
            new Auto("Clio", "Renault", 18500.0),
            // Usando punto decimal para el tipo double en Java
            new Auto("Tucson", "Hyundai", 35000.0),
            new Auto("Sentra", "Nissan", 26000.0),
            new Auto("Cronos", "Fiat", 21000.0)
        );
    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Auto> autos = autoList();

        autos.stream()
            .filter(auto -> auto.getModel().toLowerCase().contains("a"))
            .forEach(System.out::println);


    }
}

// CONSIGNAS DEL TRABAJO

/*
    1. Ordenar la lista de vehículos por precio de menor a mayor
    e imprimir por pantalla el resultado

    // * sort -> metodo propio de las listas. Sobreescribe la lista orginal
        List<Auto> autos = autoList();
        autos.sort(Comparator.comparing(Auto::getPrice));
        autos.forEach(System.out::println);

    // *  sorted -> metodo propio de streams. No sobreescribe la lista original.
        autos.stream()
            .sorted(Comparator.comparing(Auto::getPrice))
            .forEach(System.out::println);
*/
/*
    2. Ordenar la lista de vehículos por precio y por marca
    e imprimir por pantalla el resultado

        autos.stream()
            .sorted(Comparator.comparing(Auto::getPrice)
                .thenComparing(Auto::getMarca))
            .forEach(System.out::println);
*/
/*
    3. Autos cuyo precio no superen los 50000.0

        autos.stream()
            .filter(auto -> auto.getPrice() < 50000.0)
            .forEach(System.out::println);
* */
/*
    4. Autos de marca Chevrolet o Volkswagen

        autos.stream()
            .filter(auto -> Objects.equals(auto.getMarca(), "Chevrolet")
                || Objects.equals(auto.getMarca(), "Volkswagen"))
            .forEach(System.out::println);
       //
       autos.stream()
            .filter(auto -> auto.getMarca().equals("Chevrolet")
                || auto.getMarca().equals("Volkswagen"))
            .forEach(System.out::println);
* */

/*
    // Errores de capa 8 -> errores de tipeo.
    5. Autos cuyos modelos contiene al menos una "a"

        autos.stream()
            .filter(auto -> auto.getModel().toLowerCase().contains("a"))
            .forEach(System.out::println);
* */















