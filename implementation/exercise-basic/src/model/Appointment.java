package model;

import java.util.Objects;

public class Appointment {
    private Long id;
    private String namePet;
    private String kindOfPet;
    private String nameOwner;
    private String service;
    private Double cost;

    public Appointment() {
    }

    public Appointment(Long id, String namePet, String kindOfPet, String nameOwner, String service, Double cost) {
        this.id = id;
        this.namePet = namePet;
        this.kindOfPet = kindOfPet;
        this.nameOwner = nameOwner;
        this.service = service;
        this.cost = cost;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNamePet() {
        return namePet;
    }

    public void setNamePet(String namePet) {
        this.namePet = namePet;
    }

    public String getKindOfPet() {
        return kindOfPet;
    }

    public void setKindOfPet(String kindOfPet) {
        this.kindOfPet = kindOfPet;
    }

    public String getNameOwner() {
        return nameOwner;
    }

    public void setNameOwner(String nameOwner) {
        this.nameOwner = nameOwner;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appointment that = (Appointment) o;
        return Objects.equals(namePet, that.namePet) && Objects.equals(kindOfPet, that.kindOfPet) && Objects.equals(nameOwner, that.nameOwner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(namePet, kindOfPet, nameOwner);
    }

    @Override
    public String toString() {
        return "Appointment{" +
            "id=" + id +
            ", namePet='" + namePet + '\'' +
            ", kindOfPet='" + kindOfPet + '\'' +
            ", nameOwner='" + nameOwner + '\'' +
            ", service='" + service + '\'' +
            ", cost=" + cost +
            '}';
    }
}
