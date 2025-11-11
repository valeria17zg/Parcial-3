package Controllers;

import Models.Client;
import Models.Product;
import Repositories.ClientRepository;
import Repositories.ProductRepository;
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

public class RegisterProductController {

    @FXML
    private Button cancelButton;

    @FXML
    private TextField priceField;

    @FXML
    private Label priceLabel;

    @FXML
    private TableColumn<Product, UUID> idColumn;

    @FXML
    private TableColumn<Product, String> nameColumn;

    @FXML
    private TextField nameField;

    @FXML
    private Label nameLabel;

    @FXML
    private TextField stockField;

    @FXML
    private Label stockLabel;

    @FXML
    private TableColumn<Product, Double> priceColumn;

    @FXML
    private TableView<Product> productTable;

    @FXML
    private Button registerButton;

    @FXML
    private AnchorPane registerClients;

    @FXML
    private Button updateButton;

    @FXML
    private TableColumn<Product, Integer> stockColumn;

    private ProductRepository productRepository;
    private ObservableList<Product> products;

    @FXML
    void onCancelButton(ActionEvent event) {
        Product selectedProduct = productTable.getSelectionModel().getSelectedItem();

        if (selectedProduct == null) {
            showAlert("Selección requerida", "Por favor seleccione un producto para eliminar.", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Desea eliminar al producto " + selectedProduct.getName() + "?");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            try {
                ProductRepository.getProducts().removeProduct(selectedProduct);
                refreshTable();
                showAlert("Eliminado", "Producto eliminado correctamente.", Alert.AlertType.INFORMATION);
            } catch (IOException e) {
                showAlert("Error", "No se pudo eliminar al producto del archivo.", Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    void onRegisterButton(ActionEvent event) throws IOException {
        if (!validateFields()) {
            return;
        }
        String name =  nameField.getText();
        double price = Double.parseDouble(priceField.getText());
        int stock = Integer.parseInt(stockField.getText());

        Product newProduct = new Product(name, price, stock);
        ProductRepository.getProducts().addProduct(newProduct);
        showAlert("Registro exitoso", "Producto registrado correctamente", Alert.AlertType.INFORMATION);
        refreshTable();
        clear();
    }
    private Product selectedProduct;
    @FXML
    public void initialize() {
        productRepository = ProductRepository.getProducts();
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stock"));
        loadProducts();

        productTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedProduct = newSelection;
                nameField.setText(selectedProduct.getName());
                priceField.setText(String.valueOf(selectedProduct.getPrice()));
                stockField.setText(String.valueOf(selectedProduct.getStock()));
            }
        });
    }

    public void loadProducts() {
        ArrayList<Product> productsArray = ProductRepository.getProductsArray();
        products = FXCollections.observableArrayList(productsArray);
        productTable.setItems(products);

    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean validateFields() {
        if (nameField.getText().trim().isEmpty()) {
            showAlert("Campo vacío", "Por favor ingrese el nombre.", Alert.AlertType.WARNING);
            return false;
        }
        if (priceField.getText().trim().isEmpty()) {
            showAlert("Campo vacío", "Por favor ingrese el precio del producto.", Alert.AlertType.WARNING);
            return false;
        }
        if (stockField.getText().trim().isEmpty()) {
            showAlert("Campo vacío", "Por favor ingrese el stock del producto.", Alert.AlertType.WARNING);
            return false;

        }
        return true;
    }

    public void refreshTable() {
        products.clear();
        products.addAll(ProductRepository.getProductsArray());
        productTable.refresh();
    }

    public void clear(){
        nameField.clear();
        priceField.clear();
        stockField.clear();
    }

    @FXML
    void onUpdateButton(ActionEvent event) {
        if (selectedProduct == null) {
            showAlert("Selección requerida", "Por favor seleccione un producto para actualizar.", Alert.AlertType.WARNING);
            return;
        }
        if (!validateFields()) {
            return;
        }
        selectedProduct.setName(nameField.getText());
        selectedProduct.setPrice(Double.parseDouble(priceField.getText()));
        selectedProduct.setStock(Integer.parseInt(stockField.getText()));

        try {
            ClientRepository.getClients().updateArchive();
            showAlert("Éxito", "El producto ha sido actualizado correctamente.", Alert.AlertType.INFORMATION);
            refreshTable();
            clear();
        } catch (IOException e) {
            showAlert("Error", "No se pudo actualizar el archivo.", Alert.AlertType.ERROR);
        }

    }

}
