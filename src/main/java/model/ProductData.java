package model;

public class ProductData {

    private final String productName;
    private final String productPrice;

    public ProductData(String productName, String productPrice) {
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductPrice() {
        return productPrice;
    }
}
