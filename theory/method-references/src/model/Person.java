package model;

public class Person {
    public String name;
    public double height;

    public Person() {
    }

    public Person(String name, double height) {
        this.name = name;
        this.height = height;
    }

    public void sayHello(){
        System.out.println("Hi my name is " + name);
    }

    @Override
    public String toString() {
        return " Person { " +
            " name = ' " + name + '\'' +
            ", height = " + height +
            '}';
    }
}
