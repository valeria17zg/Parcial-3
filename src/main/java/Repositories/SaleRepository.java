package Repositories;

import Models.Product;
import Models.Sale;

import java.io.*;
import java.util.ArrayList;

public class SaleRepository {
    private static SaleRepository instancia;
    private static ArrayList<Sale> sales;

    private SaleRepository() {
        sales = new ArrayList<>();
        readArchive();
    }

    public static SaleRepository getSales(){
        if (instancia == null){
            instancia = new SaleRepository();
        }
        return instancia;
    }

    public static ArrayList<Sale> getSalesArray(){
        return sales;
    }



    private void readArchive(){
        try {
            BufferedReader lector = new BufferedReader(new FileReader("src/main/java/txtUsers/sales.txt"));
            String linea = "";
            while ((linea = lector.readLine()) != null) {
                System.out.println("Línea leída: " + linea);
                String[] bloques = linea.split(",");
                if (bloques.length == 5) {
                    String client = bloques[0];
                    String product = bloques[1];
                    int quantity = Integer.parseInt(bloques[2]);
                    double price = Double.parseDouble(bloques[3]);
                    double finalPrice = Double.parseDouble(bloques[4]);

                    sales.add(new Sale(client, product, quantity, price));
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("error al leer el archivo" + e.getMessage());
        }
    }

    public void addSale(Sale sale) throws IOException {
        sales.add(sale);
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/sales.txt", true))){
            writer.write(sale.getClient() + "," + sale.getProduct() + "," + sale.getQuantity() + "," + sale.getUnitPrice() + "," + sale.getFinalPrice());
            writer.newLine();

        }catch (IOException e){
            System.out.print("Error al guardar el usuario en el archivo");
        }
    }


}
