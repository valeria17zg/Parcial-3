package Controllers;

import Models.Client;
import Models.User;
import Repositories.ClientRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.ArrayList;

public class RegisterClientController {

    @FXML
    private Button cancelButton;

    @FXML
    private TableView<Client> clientTable;

    @FXML
    private TableColumn<Client, String> documentColumn;

    @FXML
    private TextField documentField;

    @FXML
    private Label documentLabel;

    @FXML
    private TableColumn<Client, String> nameColumn;

    @FXML
    private TextField nameField;

    @FXML
    private Label nameLabel;

    @FXML
    private TableColumn<Client, String> phoneColumn;

    @FXML
    private TextField phoneField;

    @FXML
    private Label phoneLabel;

    @FXML
    private Button registerButton;

    @FXML
    private AnchorPane registerClients;

    @FXML
    private Button updateButton;


    private ClientRepository clientRepository;
    private ObservableList<Client> clients;

    @FXML
    void onCancelButton(ActionEvent event) {
        Client selectedClient = clientTable.getSelectionModel().getSelectedItem();

        if (selectedClient == null) {
            showAlert("Selección requerida", "Por favor seleccione un cliente para eliminar.", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Desea eliminar al cliente " + selectedClient.getName() + "?");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            try {
                ClientRepository.getClients().removeClient(selectedClient);
                refreshTable();
                showAlert("Eliminado", "Cliente eliminado correctamente.", Alert.AlertType.INFORMATION);
            } catch (IOException e) {
                showAlert("Error", "No se pudo eliminar el cliente del archivo.", Alert.AlertType.ERROR);
            }
        }

    }

    @FXML
    void onRegisterButton(ActionEvent event) throws IOException {
        if (!validateFields()) {
            return;
        }
        String name =  nameField.getText();
        String document = documentField.getText();
        String phone = phoneField.getText();

        Client newClient = new Client(name, document, phone);
        ClientRepository.getClients().addClient(newClient);
        showAlert("Registro exitoso", "Cliente registrado correctamente", Alert.AlertType.INFORMATION);
        refreshTable();
        clear();

    }

    private Client selectedClient;

    @FXML
    public void initialize() {
        clientRepository = ClientRepository.getClients();
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        documentColumn.setCellValueFactory(new PropertyValueFactory<>("document"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        loadClients();

        clientTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedClient = newSelection;
                nameField.setText(selectedClient.getName());
                documentField.setText(selectedClient.getDocument());
                phoneField.setText(selectedClient.getTelephone());
            }
        });

    }

    public void loadClients() {
        ArrayList<Client> clientsArray = ClientRepository.getClientsArray();
        clients = FXCollections.observableArrayList(clientsArray);
        clientTable.setItems(clients);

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
        if (documentField.getText().trim().isEmpty()) {
            showAlert("Campo vacío", "Por favor ingrese el documento de identidad.", Alert.AlertType.WARNING);
            return false;
        }
        if (phoneField.getText().trim().isEmpty()) {
            showAlert("Campo vacío", "Por favor ingrese el teléfono.", Alert.AlertType.WARNING);
            return false;

        }
        return true;
    }

    public void refreshTable() {
        clients.clear();
        clients.addAll(ClientRepository.getClientsArray());
        clientTable.refresh();
    }

    public void clear(){
        nameField.clear();
        documentField.clear();
        phoneField.clear();
    }


    @FXML
    void onUpdateButton(ActionEvent event) {

        if (selectedClient == null) {
            showAlert("Selección requerida", "Por favor seleccione un cliente para actualizar.", Alert.AlertType.WARNING);
            return;
        }
        if (!validateFields()) {
            return;
        }

        selectedClient.setName(nameField.getText());
        selectedClient.setDocument(documentField.getText());
        selectedClient.setTelephone(phoneField.getText());

        try {
            ClientRepository.getClients().updateArchive();
            showAlert("Éxito", "El cliente ha sido actualizado correctamente.", Alert.AlertType.INFORMATION);
            refreshTable();
            clear();
        } catch (IOException e) {
            showAlert("Error", "No se pudo actualizar el archivo.", Alert.AlertType.ERROR);
        }
    }
}

