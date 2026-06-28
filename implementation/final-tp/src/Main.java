import model.Product;
import model.ProductType;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static List<Product> productsInit() {
        return Arrays.asList(
            // --- Existentes ---
            new Product("Apple", 20, 2500.0, ProductType.FRUITS),
            new Product("Milk", 12, 4500.9, ProductType.DAIRY),
            new Product("Bread", 8, 1200.0, ProductType.BAKERY),
            new Product("Tomato", 12, 3300.0, ProductType.VEGETABLES),

            // --- FRUITS (6 más) ---
            new Product("Banana", 50, 1800.0, ProductType.FRUITS),
            new Product("Orange", 35, 2200.0, ProductType.FRUITS),
            new Product("Strawberry", 15, 4500.0, ProductType.FRUITS),
            new Product("Grapes", 10, 5200.0, ProductType.FRUITS),
            new Product("Pineapple", 5, 6000.0, ProductType.FRUITS),
            new Product("Mango", 0, 3500.0, ProductType.FRUITS), // Stock 0 para pruebas de filtro

            // --- DAIRY (7 más) ---
            new Product("Cheese", 15, 8500.0, ProductType.DAIRY),
            new Product("Yogurt", 25, 1500.0, ProductType.DAIRY),
            new Product("Butter", 20, 3200.0, ProductType.DAIRY),
            new Product("Cream", 10, 2800.0, ProductType.DAIRY),
            new Product("Cottage Cheese", 7, 4200.0, ProductType.DAIRY),
            new Product("Eggs", 40, 5500.0, ProductType.DAIRY),
            new Product("Margarine", 18, 2100.0, ProductType.DAIRY),

            // --- VEGETABLES (8 más) ---
            new Product("Lettuce", 22, 1100.0, ProductType.VEGETABLES),
            new Product("Potato", 100, 900.0, ProductType.VEGETABLES),
            new Product("Onion", 60, 1300.0, ProductType.VEGETABLES),
            new Product("Carrot", 45, 1600.0, ProductType.VEGETABLES),
            new Product("Broccoli", 14, 2900.0, ProductType.VEGETABLES),
            new Product("Spinach", 10, 2100.0, ProductType.VEGETABLES),
            new Product("Cucumber", 18, 1500.0, ProductType.VEGETABLES),
            new Product("Garlic", 50, 800.0, ProductType.VEGETABLES),

            // --- BAKERY (5 más) ---
            new Product("Baguette", 15, 1400.0, ProductType.BAKERY),
            new Product("Croissant", 24, 900.0, ProductType.BAKERY),
            new Product("Muffin", 12, 1800.0, ProductType.BAKERY),
            new Product("Cookies", 30, 3500.0, ProductType.BAKERY),
            new Product("Cake", 4, 15000.0, ProductType.BAKERY),
            new Product("Bagel", 20, 1100.0, ProductType.BAKERY)
        );
    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        List<Product> products = productsInit();

        Map<ProductType, DoubleSummaryStatistics> averageByCategory = products
            .parallelStream()
            .collect(Collectors.groupingBy(
                Product::getCategory,
                Collectors.summarizingDouble(Product::getPrice)
            ));

        averageByCategory.forEach((type, stats) -> {
            System.out.println("Category: " + type);
            System.out.println(" - Average: " + stats.getAverage());
            System.out.println(" - Max: " + stats.getMax());
            System.out.println(" - Count: " + stats.getCount());
        });

        Optional<ProductType> mostExpensiveCategory = averageByCategory
            .entrySet()
            .parallelStream()
            .max(Comparator.comparingDouble(e -> e.getValue().getAverage()))
            .map(Map.Entry::getKey);

        System.out.println(mostExpensiveCategory);
    }
}
// sout -> System.out.println

/* CONSIGNAS DEL TRABAJO INTEGRADOS:
s
    1. Filtrar porductos por la categoria "frutas"
    2. Calcular el precio total de los productos de categoria lacteos:
    3. Obtener el producto con el precio más bajo
    4. Agrupar los productos por categoria
    5. Calcular el precio promedio de los productos por categoria
    6. Obtener la categoria con el preecio promedio mas alto:

* */

// RESOLUCION
/* 1.
        List<Product> fruits =  products.stream()
                                    .filter(product -> product.getCategory().equals(ProductType.FRUITS))
                                    .toList();

        for (Product fruit : fruits){
            System.out.println(fruit);
        }
* */
/* 2.
        double totalCostDairy = products.stream()
                .filter(product -> product.getCategory().equals(ProductType.DAIRY))
                    .mapToDouble(Product::getPrice)
                        .sum();

        System.out.println("Total DAIRY cost is: " + totalCostDairy );
* */
/* 3.
        Optional<Product> lowestProduct = products.stream()
            .reduce((a,b) -> a.getPrice() < b.getPrice() ? a : b );
        //
        Optional<Product> lowestProduct = products.stream()
            .min(Comparator.comparingDouble(Product::getPrice));
        //
        Product lowestProduct = products.stream()
            .min(Comparator.comparingDouble(Product::getPrice))
                .orElse(null);
* */
/* 4.
        Map<ProductType, List<Product>> productsGroup = products.stream()
            .collect(Collectors.groupingBy(Product::getCategory));

        productsGroup.forEach((key , value) -> {
            System.out.println(key + ": " + value);
        });
* */

/*
        Map<ProductType, Double> averageByCategory = products.stream()
            .collect(Collectors.groupingBy(
                    Product::getCategory,
                    Collectors.averagingDouble(Product::getPrice)
                ));
        averageByCategory.forEach((category, average) -> {
            System.out.println(category + ": " + average);
        });
        //
        Map<ProductType, DoubleSummaryStatistics> averageByCategory = products.stream()
            .collect(Collectors.groupingBy(
                    Product::getCategory,
                    Collectors.summarizingDouble(Product::getPrice)
                ));

        averageByCategory.forEach((type, stats) -> {
            System.out.println("Category: " + type);
            System.out.println(" - Average: " + stats.getAverage());
            System.out.println(" - Max: " + stats.getMax());
            System.out.println(" - Count: " + stats.getCount());
        });

*/

/*
        Optional<ProductType> mostExpensiveCategory = averageByCategory
            .entrySet()
                .parallelStream()
                    .max(Comparator.comparingDouble(Map.Entry::getValue))
                        .map(Map.Entry::getKey);

        System.out.println(mostExpensiveCategory);
        //
        Optional<ProductType> mostExpensiveCategory = averageByCategory
            .entrySet()
            .parallelStream()
            .max(Comparator.comparingDouble(e -> e.getValue().getAverage()))
            .map(Map.Entry::getKey);

        System.out.println(mostExpensiveCategory);

* */

