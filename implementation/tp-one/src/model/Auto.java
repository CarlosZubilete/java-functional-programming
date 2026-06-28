package model;

public class Auto {


    private String model;
    private String marca;
    private double price;

    public Auto() {
    }

    public Auto(String model, String marca, double price) {
        this.model = model;
        this.marca = marca;
        this.price = price;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    @Override
    public String toString() {
        return " Auto {" +
            " model = '" + model + '\'' +
            ", marca = '" + marca + '\'' +
            ", price = " + price +
            '}';
    }
}
