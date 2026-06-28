package model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private Long id;
    private Client client;
    private Double total;
    private OrderState state;
    private MethodPaid methodPaid;
    private List<Product> productList = new ArrayList<>();

    public Order() {
    }

    public Order(Long id, Client client, Double total, OrderState state, MethodPaid methodPaid, List<Product> productList) {
        this.id = id;
        this.client = client;
        this.total = total;
        this.state = state;
        this.methodPaid = methodPaid;
        this.productList = productList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public OrderState getState() {
        return state;
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public MethodPaid getMethodPaid() {
        return methodPaid;
    }

    public void setMethodPaid(MethodPaid methodPaid) {
        this.methodPaid = methodPaid;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    @Override
    public String toString() {
        return "Order{" +
            "id=" + id +
            ", client=" + client +
            ", total=" + total +
            ", state=" + state +
            ", methodPaid=" + methodPaid +
            ", productList=" + productList +
            '}';
    }
}
