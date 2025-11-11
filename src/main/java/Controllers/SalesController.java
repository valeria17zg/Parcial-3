package Controllers;

import Models.Client;
import Models.Product;
import Models.Sale;
import Repositories.ClientRepository;
import Repositories.ProductRepository;
import Repositories.SaleRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class SalesController {


    @FXML
    private Button calculateButton;

    @FXML
    private ComboBox<String> boxClient;

    @FXML
    private ComboBox<String> boxProduct;

    @FXML
    private TableColumn<Sale, String> clientColumn;

    @FXML
    private Label clientLabel;

    @FXML
    private TableColumn<Sale, Integer> cuantityColumn;

    @FXML
    private Label dateLabel;

    @FXML
    private TableColumn<Sale, Double> finalPriceColumn;

    @FXML
    private TableColumn<Sale, UUID> idColumn;

    @FXML
    private TableColumn<Sale, Double> priceColumn;

    @FXML
    private Label priceLabel;

    @FXML
    private Label priceLabel1;

    @FXML
    private TableColumn<Sale, String> productColumn;

    @FXML
    private Label productLabel;

    @FXML
    private Label quantityLabel;

    @FXML
    private Button registerButton;

    @FXML
    private AnchorPane registerClients;

    @FXML
    private TableView<Sale> salesTable;

    @FXML
    private Label showDateLabel;

    @FXML
    private Label showFinalPriceLabel;

    @FXML
    private Label showPriceLabel;

    @FXML
    private TextField quantityField;

    private SaleRepository saleRepository;
    private ObservableList<Sale> sales;

    ClientRepository clientRepo = ClientRepository.getClients();
    ArrayList<Client> clients = ClientRepository.getClientsArray();
    ProductRepository productRepo = ProductRepository.getProducts();
    ArrayList<Product> products = ProductRepository.getProductsArray();

    private double selectedUnitPrice = 0;
    @FXML
    public void initialize() {

        saleRepository = SaleRepository.getSales();
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        clientColumn.setCellValueFactory(new PropertyValueFactory<>("client"));
        productColumn.setCellValueFactory(new PropertyValueFactory<>("product"));
        cuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        finalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("finalPrice"));

        ObservableList<String> clientNames = FXCollections.observableArrayList();
        for (Client c : clients) {
            clientNames.add(c.getName());
        }
        boxClient.setItems(clientNames);

        ObservableList<String> productNames = FXCollections.observableArrayList();
        for (Product p : products) {
            productNames.add(p.getName());
        }
        boxProduct.setItems(productNames);


        loadSales();

    }


    private void calculateFinalPrice() {
        try {
            int quantity = Integer.parseInt(quantityField.getText());
            double total = selectedUnitPrice * quantity;
            showFinalPriceLabel.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            showFinalPriceLabel.setText("0");
        }
    }

    public void loadSales() {
        ArrayList<Sale> salesArray = SaleRepository.getSalesArray();
        sales = FXCollections.observableArrayList(salesArray);
        salesTable.setItems(sales);

    }


    @FXML
    void onBoxClient(ActionEvent event) {

    }

    @FXML
    void onBoxProduct(ActionEvent event) {
        String selectedProduct = boxProduct.getValue();
        if (selectedProduct != null) {
            for (Product p : products) {
                if (p.getName().equals(selectedProduct)) {
                    selectedUnitPrice = p.getPrice();
                    showPriceLabel.setText(String.valueOf(selectedUnitPrice));
                    break;
                }
            }
        }
    }

    @FXML
    void onRegisterButton(ActionEvent event) throws IOException {
        String clientName = boxClient.getValue();
        String document = "";
        for (Client c : clients) {
            if (c.getName().equals(clientName)) {
                document = c.getDocument();
                break;
            }
        }
        String productName = boxProduct.getValue();
        int quantity = Integer.parseInt(quantityField.getText());
        double unitPrice = 0;
        double finalPrice = 0;
        for (Product p : products) {
            if (p.getName().equals(productName)) {
                unitPrice  = p.getPrice();
                finalPrice = unitPrice * quantity;
                break;
            }
        }

        Sale newSale = new Sale(document, productName, quantity, unitPrice);
        newSale.setUnitPrice(unitPrice);
        saleRepository.addSale(newSale);
        loadSales();

    }


    @FXML
    void onCalculateButton(ActionEvent event) {
        calculateFinalPrice();
    }

}
