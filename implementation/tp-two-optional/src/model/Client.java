package model;

public class Client {

    private static Long count = 0L;

    private final Long id;
    private String name;
    private String surname;
    private String address;
    private String phone;

    public Client() {
        this.id = buildId();
    }

    public Client(String name, String surname, String address, String phone) {
        this.id = buildId();
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return " Client {" +
            " id = " + id +
            ", name = '" + name + '\'' +
            ", surname = '" + surname + '\'' +
            ", address = '" + address + '\'' +
            ", phone = '" + phone + '\'' +
            '}';
    }

    private Long buildId(){
        return ++count;
    }

}
