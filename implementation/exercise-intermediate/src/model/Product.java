package model;

public class Product {

    private static int count = 0;
    private final Long id;
    private String name;
    private String code;
    private ProductCategory category;
    private Integer quantity;
    private Double unitPrice;

    public Product() {
        this.id = buildId();
    }

    public Product(String code, String name, ProductCategory category, Integer quantity, Double unitPrice) {
        this.id = buildId();
        this.code = code;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public Long getId() {
        return id;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private Long buildId() {
        return (long) ++count;
    }

    @Override
    public String toString() {
        return "Product{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", code='" + code + '\'' +
            ", category=" + category +
            ", quantity=" + quantity +
            ", unitPrice=" + unitPrice +
            '}';
    }
}
