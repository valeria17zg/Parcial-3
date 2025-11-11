package Models;

import Repositories.ProductRepository;

import java.util.UUID;

public class Sale {
    private UUID id;
    private String client;
    private String product;
    private double unitPrice;
    private double finalPrice;
    private int  quantity;



    public double findPrice(){
        Product p = ProductRepository.getProducts().getProductByName(product);
        if (p != null) {
            return p.getPrice();
        }
        return 0;
    }

    public Sale(String client, String product, int quantity, double unitPrice) {
        this.id = UUID.randomUUID();
        this.client = client;
        this.product = product;
        this.unitPrice = findPrice();
        this.finalPrice = unitPrice * quantity;
        this.quantity = quantity;

        Product p = ProductRepository.getProducts().getProductByName(product);
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public UUID getId() {
        return id;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "client='" + client + '\'' +
                ", product='" + product + '\'' +
                ", finalPrice=" + finalPrice +
                ", quantity=" + quantity +
                '}';
    }
}
