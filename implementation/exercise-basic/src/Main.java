import model.Appointment;

import java.util.*;
import java.util.stream.Collectors;

public class Main {


    public static List<Appointment> appointments() {
        return List.of(
            new Appointment(1L, "Max", "Perro",
                "Luis", "Consulta", 12000.0),
            new Appointment(2L, "Milo", "Gato",
                "Carla", "Vacunacion", 18000.0),
            new Appointment(3L, "Lola", "Perro",
                "Marcos", "Cirugia", 55000.0),
            new Appointment(4L, "Nina", "Conejo",
                "Lucia", "Control", 9000.0),
            new Appointment(5L, "Simba", "Gato",
                "Carla", "Consulta", 13000.0),
            new Appointment(6L, "Rocky", "Perro",
                "Pedro", "Vacunacion", 17000.0),
            new Appointment(7L, "Kiwi", "Ave",
                "Sofia", "Consulta", 11000.0),
            new Appointment(8L, "Toby", "Perro",
                "Luis", "Control", 10000.0),
            new Appointment(9L, "Mora", "Gato",
                "Valeria", "Cirugia", 60000.0),
            new Appointment(10L, "Bruno", "Perro",
                "Marcos", "Consulta", 14000.0),
            new Appointment(11L, "Rocky", "Perro",
                "Pedro", "Control", 27000.0)
        );
    }

    public static void main(String[] args) {


        System.out.println("1\n");

        List<String> nameWithConsult = appointments().stream()
            // Filter the list
            .filter(appointment -> appointment.getService().toUpperCase().equals("CONSULTA"))
            // Obtain the pet's name and add into the list of string
            .map(Appointment::getNamePet)
            // Sort the strings alphabetically
            .sorted()
            // Collect into the new list.
            .toList();

        System.out.println("Pet's name with service was a consult: " + nameWithConsult);

        System.out.println("\n2\n");

        Double totalBilled = appointments().stream()
            .map(Appointment::getCost)
            .reduce(0.0, Double::sum);
        //.reduce(0.0, (accumulator, element) -> accumulator + element);

        System.out.println("Total billed for the day: " + totalBilled);


        System.out.println("\n3\n");

        Map<String, Long> numberOfAppointments = appointments().stream()
            .collect(Collectors.groupingBy(
                Appointment::getKindOfPet, // Group by specie
                Collectors.counting() // count
            ));
        /*
            .collect(Collectors.toMap(
                Appointment::getKindOfPet, // Key :
                appointment -> 1L, // Init value: 1 for each pet into.
                (existing, replacement) -> existing + replacement
            ));
        */
        System.out.println("Quantity of appointment for each specie: " + numberOfAppointments);


        System.out.println("\n4\n");

        final Double comparing = 15000.0;
        List<String> namesGreaterThan = appointments().stream()
            .filter(appointment -> appointment.getCost() >= comparing)
            .map(Appointment::getNameOwner)
            .distinct()
            .toList();
        /*
            .collect(Collectors.toMap(
                Appointment::getNameOwner,
                Appointment::getNameOwner,
                (existing, replacement) -> existing
            ))
            .values()
            .stream()
            .toList();
        */
        System.out.println("List of pet owner name greater than " + comparing + ": " + namesGreaterThan);


        System.out.println("\n5\n");

        String serviceMostRequested = appointments().stream()
            .collect(Collectors.groupingBy(
                Appointment::getService,
                Collectors.counting())
            )
            // new map list  <Key = service , Value = quantity>
            .entrySet()
            .stream()
            // Find the max comparing the value
            .max(Map.Entry.comparingByValue())
            // if the box (Optional) has something, we just got with the key
            .map(Map.Entry::getKey)
            .orElse("There's no services registered");
        /*
            .reduce((a, b) -> a.getValue() > b.getValue() ? a : b)
            .toString();
        */

        System.out.println("Service most required for today: " + serviceMostRequested);
    }
}



/*
    1. Get a list with name's pet that they got as a service a CONSULTA.
    Also, sort the list alphabetically.

    2. Calculate the total amount billed for the day.

    3. Get the quantity of appointments made for each kind of pet (example : PERRO -> 5, GATO -> 3)

    4. Get of the list of pet owner name where the appointment was greater than 15.000 , without repeat

    5. Extra point: get which service was the most requested.
* */












