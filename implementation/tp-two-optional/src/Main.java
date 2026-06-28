import model.Client;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    private static List<Client> clients() {
        return Arrays.asList(
            new Client("Carlos", "Casanova", null, "1122334455"),
            new Client("Mariano", "Belgrano", "Av. Libertador 123", "1122334455"),
            new Client("Lucía", "Méndez", "Calle Falsa 123", null),
            new Client("Julian", "Alvarez", null, null),
            new Client("Martina", "Sosa", "Sarmiento 450", "1199887766"),
            new Client("Roberto", "Gómez", null, "1144556677"),
            new Client("Sofía", "Pérez", "9 de Julio 100", null),
            new Client("Esteban", "Quito", "España 22", "1133221100"),
            new Client("Ana", "López", null, null),
            new Client("Facundo", "Quiroga", "La Rioja 88", "1166554433"),
            new Client("Paola", "Argento", null, "1155443322"),
            new Client("Enzo", "Fernández", "River Plate 1901", null),
            new Client("Micaela", "García", "Belgrano 500", "1177889900"),
            new Client("Ricardo", "Fort", null, "1111111111"),
            new Client("Elena", "White", "Evergreen Terrace 742", null),
            new Client("Bruno", "Diaz", null, null),
            new Client("Victoria", "Ocampo", "Florida 200", "1122446688"),
            new Client("Lionel", "Messi", "Rosario 10", "1133557799"),
            new Client("Sandra", "Bullock", null, "1100009988"),
            new Client("Oscar", "Alba", "Colon 45", null)
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Client> clientList = clients();


        while (true){

            System.out.println("Enter the client ID (O to exit): ");
            long idToFind =  sc.nextLong();

            if (idToFind == 0L) break;

            Optional<Client> isThereClient = existingClient(clientList,idToFind);

            isThereClient.ifPresentOrElse(
                client -> {
                    String address = Optional
                                        .ofNullable(client.getAddress())
                                        .orElse("Client doesn't have address upload");

                    System.out.println("Address: " +address);
                },
                () -> System.out.println("Client doesn't found (404)")

            );
            System.out.println("\n");
            // cleanScreen();

        }
        System.out.println("Bye");
        sc.close();
    }

    private static Optional<Client> existingClient(List<Client> clients, Long id){
        return clients.stream()
            .filter(client -> client.getId().equals(id))
            .findFirst();
    }

    public static void cleanScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.println("Error to clean Screen " + e.getMessage());
        }
    }

}

/*
    Métodos de optionals:

    STATIC METHODS:
        - empty():  creates an empty optional
        - of(value): creates an optional with a value. Throw exception if the value is null.
        - ofNullable(value): creates an optional. It can be empty if the value is null.

    METHOD:
        - isPresent(): return TRUE if there is a value.
        - isEmpty(): return TRUE if there is not a value.
        - get(): return the value. Throw an exception if it is empty.
        - orElse(value): return the value or another by defect.
        - orElseGet(Supplier): return the value or execute a function by defect.
        - orlElseThrow(): Throw NoSuchElementException if there's no value.
*/

/*
      if (isThereClient.isPresent()){
            Client client = isThereClient.get();
            if (Objects.nonNull(client.getAddress()))
                System.out.println("Dirección : " + client.getAddress());
            else
                System.out.println("El cliente no tiene dirección cargada.");
        } else
            System.out.println("404. Cliente no encontrado.");

        System.out.println("Ingrese el id del cliente: ");
        idToFind = sc.nextLong();
        System.out.println("\nPRESS O TO EXIT THE PROGRAM");
* */

/*

* */