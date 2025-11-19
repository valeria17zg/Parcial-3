package Controllers;

import Models.Doctor;
import Models.Patient;
import Models.User;
import Repositories.DoctorRepository;
import Repositories.PatientRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.ArrayList;

public class RegisterDoctorController {

    @FXML
    private Button cancelButton;

    @FXML
    private TableView<Doctor> clientTable;

    @FXML
    private TableColumn<Doctor, String> documentColumn;

    @FXML
    private TextField documentField;

    @FXML
    private Label documentLabel;

    @FXML
    private TableColumn<Doctor, String> nameColumn;

    @FXML
    private TextField nameField;

    @FXML
    private Label nameLabel;

    @FXML
    private TableColumn<Doctor, String> phoneColumn;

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

    private ObservableList<Doctor> doctors;

    @FXML
    void onCancelButton(ActionEvent event) {
        Doctor selectedDoctor = clientTable.getSelectionModel().getSelectedItem();

        if (selectedDoctor == null) {
            showAlert("Selección requerida", "Por favor seleccione un médico para eliminar.", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Desea eliminar al médico " + selectedDoctor.getName() + "?");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            try {
                DoctorRepository.getDoctors().removeDoctor(selectedDoctor);
                refreshTable();
                showAlert("Eliminado", "Médico eliminado correctamente.", Alert.AlertType.INFORMATION);
            } catch (IOException e) {
                showAlert("Error", "No se pudo eliminar el médico del archivo.", Alert.AlertType.ERROR);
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
        Doctor newDoctor = new Doctor(name, document, phone);
        DoctorRepository.getDoctors().addDoctor(newDoctor);
        showAlert("Registro exitoso", "Médico registrado correctamente", Alert.AlertType.INFORMATION);
        refreshTable();
        clear();

    }

    private Doctor selectedDoctor;

    @FXML
    public void initialize() {
        doctors = FXCollections.observableArrayList();
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        documentColumn.setCellValueFactory(new PropertyValueFactory<>("document"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        loadClients();

        clientTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedDoctor = newSelection;
                nameField.setText(selectedDoctor.getName());
                documentField.setText(selectedDoctor.getDocument());
                phoneField.setText(selectedDoctor.getTelephone());
            }
        });

    }

    public void loadClients() {
        DoctorRepository.getDoctors();
        ArrayList<Doctor> list = DoctorRepository.getDoctorsArray();
        if (list == null) {
            list = new ArrayList<>();
        }
        doctors.setAll(DoctorRepository.getDoctorsArray());
        clientTable.setItems(doctors);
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
        if (!documentField.getText().matches("\\d+")) {
            showAlert("Error", "El documento solo debe contener números.", Alert.AlertType.ERROR);
            return false;
        }
        if (phoneField.getText().trim().isEmpty()) {
            showAlert("Campo vacío", "Por favor ingrese el teléfono.", Alert.AlertType.WARNING);
            return false;
        }
        if (!phoneField.getText().matches("\\d+")) {
            showAlert("Error", "El teléfono solo debe contener números.", Alert.AlertType.ERROR);
            return false;
        }
        return true;
    }

    public void refreshTable() {
        doctors.setAll(DoctorRepository.getDoctorsArray());
        clientTable.setItems(FXCollections.observableArrayList(doctors));
        clientTable.refresh();
    }

    public void clear(){
        nameField.clear();
        documentField.clear();
        phoneField.clear();
    }


    @FXML
    void onUpdateButton(ActionEvent event) {
        if (selectedDoctor == null) {
            showAlert("Selección requerida", "Por favor seleccione un médico para actualizar.", Alert.AlertType.WARNING);
            return;
        }
        if (!validateFields()) {
            return;
        }

        selectedDoctor.setName(nameField.getText());
        selectedDoctor.setDocument(documentField.getText());
        selectedDoctor.setTelephone(phoneField.getText());

        try {
            DoctorRepository.getDoctors().updateArchive();
            showAlert("Éxito", "El médico ha sido actualizado correctamente.", Alert.AlertType.INFORMATION);
            refreshTable();
            clear();
        } catch (IOException e) {
            showAlert("Error", "No se pudo actualizar el archivo.", Alert.AlertType.ERROR);
        }
    }
}

