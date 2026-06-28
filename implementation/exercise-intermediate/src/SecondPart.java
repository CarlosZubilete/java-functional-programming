import model.*;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static data.OrdersData.orders;

public class SecondPart {
    public static void main(String[] arg) {
        System.out.println("\n========================== SECOND PART ===============================================\n");

        // 4. Calculate the mount sold by category, considering uniquely orders <<PAID>>.
        // The result must be a Map<String, Double> (For example: <<TECHNOLOGY = 425000.0>>)

        Map<ProductCategory, Double> totalMountByCategory = orders().stream()
            .filter(order -> order.getState().equals(OrderState.PAID))
            .flatMap(products -> products.getProductList().stream())
            .collect(Collectors.groupingBy(
                Product::getCategory,
                Collectors.summingDouble(p -> p.getQuantity() * p.getUnitPrice())
                //Collectors.summingDouble(Product::getQuantity * Product::getUnitPrice)
            ));

        System.out.println(totalMountByCategory);

        System.out.println("\n=========================================================================\n");

        // 6. Get the order of the greater total between the orders <<PAID>>, returning an Optional<Order>
        Optional<Order> greaterTotalOrder = orders().stream()
            .filter(order -> order.getState().equals(OrderState.PAID))
            .max(Comparator.comparing(Order::getTotal));
        /*
            .collect(Collectors.maxBy(
                Comparator.comparing(Order::getTotal)
            )).orElse(null);
        * */

        greaterTotalOrder.ifPresent((order) ->
            System.out.println("The order of the greater total between the orders\n" + order)
        );

        System.out.println("\n=========================================================================\n");

        // 7. With the previous point, get an Optional<String> with the mail of the most expensive order:
        // - If the is null or is empty, the Optional must be empty.
        // - If exists , return in Lowercase
        // - Don't use conditional, resolve with Optional chain.

        Optional<String> emailOfMostExpensive = greaterTotalOrder
            .map(Order::getClient)
            .map(Client::getEmail)
            .filter(email -> !email.isBlank()) // if it's empty, the Optional become empty.
            .map(String::toLowerCase);

        /*
        greaterTotalOrder.ifPresentOrElse(
            order -> {
                String email = Optional
                    .ofNullable(order.getClient().getEmail())
                    .orElse("Order doesn't have an client's email");

                System.out.println("Client's email: " + email.toLowerCase());
            },
            Optional::empty
            // () -> Optional.empty()
        );
        **/

        System.out.println("Client's email: " + emailOfMostExpensive);


        System.out.println("\n=========================================================================\n");

        // 8. Repeat the same exercise from point two using parallelStream() and compare it whit the result
        // when you did stream().

        // POINT 2 EXERCISE

        long startTime = System.nanoTime();

        Double totalBilled = orders().stream()
            .filter(element -> element.getState().equals(OrderState.PAID))
            .map(Order::getTotal)
            .reduce(0.0, Double::sum);
        long endTime = System.nanoTime();

        System.out.println("Total billed with state order in <<PAID>>:  " + totalBilled);
        System.out.println("Time the operation whit Stream() was: " + ((endTime - startTime)));

        System.out.println("\n");

        startTime = System.nanoTime();
        totalBilled = orders().stream()
            .parallel()
            .filter(element -> element.getState().equals(OrderState.PAID))
            .map(Order::getTotal)
            .reduce(0.0, Double::sum);
        endTime = System.nanoTime();

        System.out.println("Total billed with state order in <<PAID>>:  " + totalBilled);
        System.out.println("Time the operation whit parallel() was: " + ((endTime - startTime)));

        /*
         * The stream() last a haft time than time that parallel();
         * */
    }
}


/*
    4. Calculate the mount sold by category, considering uniquely orders <<PAID>>.
        The result must be a Map<String, Double> (For example: <<TECHNOLOGY = 425000.0>>)

    6. Get the order of the greater total between the orders <<PAID>>, returning an Optional<Order>

    7. With the previous point, get an Optional<String> with the mail of the most expensive order:
        - If the is null or is empty, the Optional must be empty.
        - If exists , return in Lowercase
        - Don't use conditional, resolve with Optional chain.

    8. Repeat the same exercise from point two using parallelStream() and compare it whit the result
        when you did stream().
*/