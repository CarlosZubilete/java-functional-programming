import model.Order;
import model.OrderState;
import model.Product;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static data.OrdersData.orders;

public class FirstPart {

    public static void main(String[] args) {
        System.out.println("\n========================== FIRST PART ===============================================\n");

        //   1. Obtain a list with IDs with the orders state is <<PAID>>
        //   and where the total is greater than 50000.0

        List<Long> stateOrderPaid = orders().stream()
            .filter(element -> element.getState().equals(OrderState.PAID))
            .filter(element -> element.getTotal() > 50000.0)
            .sorted(Comparator.comparing(Order::getTotal))
            .map(Order::getId)
            .toList();

        System.out.println("List whit IDs that the orders state is <<PAID>> and greater than 50000.0: " + stateOrderPaid);

        System.out.println("\n=========================================================================\n");

        //  2. Calculate total billed, considering uniquely the orders with state <<PAID>>

        Double totalBilled = orders().stream()
            .filter(element -> element.getState().equals(OrderState.PAID))
            .map(Order::getTotal)
            .reduce(0.0, Double::sum);

        System.out.println("Total billed with state order in <<PAID>>:  " + totalBilled);

        System.out.println("\n=========================================================================\n");


        // 3. Generate a Map<String , Long> that indicates the quantity of orders for state (Example: <<PAID>> = 8)

        Map<OrderState, Long> countStateOrder = orders().stream()
            .collect(Collectors.groupingBy(
                Order::getState,
                Collectors.counting()
            ));

        System.out.println("Quantity of orders for state: " + countStateOrder);

        System.out.println("\n=========================================================================\n");

        // 4. Get the three most selling product, considering the total quantity sold
        // (adding quantities of different orders). It just considered product where the state <<PAID>>.

        List<Product> topThreeProduct = orders().stream()
            .filter(element -> element.getState().equals(OrderState.PAID))
            .map(Order::getProductList)
            .flatMap(Collection::stream)
            .collect(Collectors.toMap(
                Product::getName,
                model -> model,
                // IMMUTABLE WAY
                (p1, p2) -> new Product(
                    p1.getCode(),
                    p1.getName(),
                    p1.getCategory(),
                    p1.getQuantity() + p2.getQuantity(), // new field
                    p1.getUnitPrice()
                )
            /* MUTABLE WAY.
                (existing, replacement) -> {
                    existing.setQuantity(existing.getQuantity() + replacement.getQuantity());
                    return existing;
                }
             */
            ))
            .values()
            .stream()
            .sorted(Comparator.comparing(Product::getQuantity).reversed())
            .limit(3)
            .toList();

        System.out.println("Top 3 products most selling: ");
        for (Product p : topThreeProduct) {
            System.out.println("Name: " + p.getName() + ", total_quantity: " + p.getQuantity());
        }

        System.out.println("\n=========================================================================\n");

    }
}


/*
    1. Obtain a list with IDs with the orders state is <<PAID>> and where the total is greater than 50000.0

    2. Calculate total billed, considering uniquely the orders with state <<PAID>>

    3. Generate a Map<String , Long> that indicates the quantity of orders for state (Example: <<PAID>> = 8)

    4. Get the three most selling product, considering the total quantity sold
    ( adding quantities of different orders). It just considered product where the state <<PAID>>.

* */
