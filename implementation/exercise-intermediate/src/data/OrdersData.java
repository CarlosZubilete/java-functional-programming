package data;


import model.*;

import java.util.List;

public class OrdersData {
    public static List<Order> orders() {
        return List.of(

            new Order(1L, new Client("Luis", "luis@mail.com"), 85000.0, OrderState.PAID, MethodPaid.CARD, List.of(
                new Product("P1", "Notebook Lenovo", ProductCategory.TECHNOLOGY, 1, 80000.0),
                new Product("P2", "Mouse Logitech", ProductCategory.TECHNOLOGY, 1, 5000.0)
            )),

            new Order(2L, new Client("Carla", "carla@mail.com"), 45000.0, OrderState.PENDING, MethodPaid.TRANSFER, List.of(
                new Product("P3", "Aspiradora", ProductCategory.HOME, 1, 45000.0)
            )),

            new Order(3L, new Client("Marcos", "marcos@mail.com"), 120000.0, OrderState.PAID, MethodPaid.CARD, List.of(
                new Product("P4", "iPhone", ProductCategory.TECHNOLOGY, 1, 120000.0)
            )),

            new Order(4L, new Client("Lucia", null), 30000.0, OrderState.CANCELLED, MethodPaid.CASH, List.of(
                new Product("P5", "Silla Oficina", ProductCategory.HOME, 1, 30000.0)
            )),

            new Order(5L, new Client("Pedro", ""), 60000.0, OrderState.PAID, MethodPaid.TRANSFER, List.of(
                new Product("P6", "Monitor Samsung", ProductCategory.TECHNOLOGY, 2, 30000.0)
            )),

            new Order(6L, new Client("Sofia", "sofia@mail.com"), 20000.0, OrderState.PAID, MethodPaid.CASH, List.of(
                new Product("P7", "Libro Java", ProductCategory.BOOK, 2, 10000.0)
            )),

            new Order(7L, new Client("Valeria", "valeria@mail.com"), 15000.0, OrderState.PENDING, MethodPaid.CARD, List.of(
                new Product("P8", "Lampara", ProductCategory.HOME, 3, 5000.0)
            )),

            new Order(8L, new Client("Martin", "martin@mail.com"), 95000.0, OrderState.PAID, MethodPaid.CARD, List.of(
                new Product("P9", "Tablet Samsung", ProductCategory.TECHNOLOGY, 1, 90000.0),
                new Product("P2", "Mouse Logitech", ProductCategory.TECHNOLOGY, 1, 5000.0)
            )),

            new Order(9L, new Client("Ana", "ana@mail.com"), 70000.0, OrderState.PAID, MethodPaid.TRANSFER, List.of(
                new Product("P10", "Heladera", ProductCategory.HOME, 1, 70000.0)
            )),

            new Order(10L, new Client("Javier", null), 18000.0, OrderState.CANCELLED, MethodPaid.CASH, List.of(
                new Product("P11", "Libro Spring", ProductCategory.BOOK, 1, 18000.0)
            )),

            new Order(11L, new Client("Paula", "paula@mail.com"), 40000.0, OrderState.PAID, MethodPaid.CARD, List.of(
                new Product("P12", "Auriculares Sony", ProductCategory.TECHNOLOGY, 2, 20000.0)
            )),

            new Order(12L, new Client("Diego", ""), 25000.0, OrderState.PAID, MethodPaid.TRANSFER, List.of(
                new Product("P13", "Cafetera", ProductCategory.HOME, 1, 25000.0)
            )),

            new Order(13L, new Client("Flor", "flor@mail.com"), 110000.0, OrderState.PAID, MethodPaid.CARD, List.of(
                new Product("P4", "iPhone", ProductCategory.TECHNOLOGY, 1, 110000.0)
            )),

            new Order(14L, new Client("Nicolas", "nico@mail.com"), 10000.0, OrderState.PENDING, MethodPaid.CASH, List.of(
                new Product("P14", "Libro Clean Code", ProductCategory.BOOK, 1, 10000.0)
            )),

            new Order(15L, new Client("Camila", "camila@mail.com"), 52000.0, OrderState.PAID, MethodPaid.CARD, List.of(
                new Product("P15", "Smartwatch", ProductCategory.TECHNOLOGY, 1, 52000.0)
            ))
        );
    }

}
