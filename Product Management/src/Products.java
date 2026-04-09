import java.io.Serializable;

public class Products implements Serializable {
    private String productName;
    private String productID;
    private Double price;
    private String brand;
    private String describe;

    public Products(){}

    public Products(String productID, String productName, Double price, String brand, String describe) {
        this.productName = productName;
        this.productID = productID;
        this.price = price;
        this.brand = brand;
        this.describe = describe;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductID() {
        return productID;
    }
    public void setProductID(String productID) {
        this.productID = productID;
    }

    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDescribe() {
        return describe;
    }
    public void setDescribe(String describe) {
        this.describe = describe;
    }

    @Override
    public String toString() {
        return String.format("ID: %-5s|Name: %-20s| price: %-20f|Brand: %-15s|Des: %-30s",
                productID, productName, price, brand, describe);
    }
}
