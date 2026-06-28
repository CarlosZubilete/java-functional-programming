public class Main {
    public static void main(String[] args) {

        // Example One:
        IAnimal bird = new IAnimal() {
            @Override
            public void makeSound() {
                System.out.println("PIO PIO PIO");
            }
        };

        bird.makeSound();

        // Example Two :
        new IVehicle() {
            private String type;

            public void drive(String type) {
                System.out.println("I'm driving a " + type);
            }
        }.drive("Car");

    }
}