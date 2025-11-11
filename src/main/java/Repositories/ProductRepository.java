package Repositories;

import Models.Client;
import Models.Product;

import java.io.*;
import java.util.ArrayList;

public class ProductRepository {
    private static ProductRepository instancia;
    private static ArrayList<Product> products;

    private ProductRepository() {
        products = new ArrayList<>();
        readArchive();
    }

    public static ProductRepository getProducts(){
        if (instancia == null){
            instancia = new ProductRepository();
        }
        return instancia;
    }

    public static ArrayList<Product> getProductsArray(){
        return products;
    }



    private void readArchive(){
        try {
            BufferedReader lector = new BufferedReader(new FileReader("src/main/java/txtUsers/products.txt"));
            String linea = "";
            while ((linea = lector.readLine()) != null) {
                System.out.println("Línea leída: " + linea);
                String[] bloques = linea.split(",");
                if (bloques.length == 3) {
                    String name = bloques[0];
                    double price = Double.parseDouble(bloques[1]);
                    int stock = Integer.parseInt(bloques[2]);
                    products.add(new Product(name, price, stock));
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("error al leer el archivo" + e.getMessage());
        }
    }

    public void addProduct(Product product) throws IOException {
        products.add(product);
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/products.txt", true))){
            writer.write(product.getName() + "," + product.getPrice() + "," + product.getStock());
            writer.newLine();

        }catch (IOException e){
            System.out.print("Error al guardar el usuario en el archivo");
        }
    }

    public void removeProduct(Product product) throws IOException {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(product.getId())) {
                products.remove(i);
                break;
            }
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/products.txt", false))) {
            for (Product c : products) {
                writer.write(c.getName() + "," + c.getPrice() + "," + c.getStock());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al reescribir el archivo", e);
        }
    }

    public Product getProductByName(String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

}
