package Controllers;

import Models.Patient;
import Models.User;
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

public class RegisterPatientController {

    @FXML
    private Button cancelButton;

    @FXML
    private TableView<Patient> clientTable;

    @FXML
    private TableColumn<Patient, String> documentColumn;

    @FXML
    private TextField documentField;

    @FXML
    private Label documentLabel;

    @FXML
    private TableColumn<Patient, String> nameColumn;

    @FXML
    private TableColumn<Patient, String> levelColumn;

    @FXML
    private TextField nameField;

    @FXML
    private Label nameLabel;

    @FXML
    private TableColumn<Patient, String> phoneColumn;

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

    @FXML
    private ComboBox<String> levelComboBox;

    private ObservableList<Patient> patients;


    @FXML
    void onCancelButton(ActionEvent event) {
        Patient selectedPatient = clientTable.getSelectionModel().getSelectedItem();

        if (selectedPatient == null) {
            showAlert("Selección requerida", "Por favor seleccione un paciente para eliminar.", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Desea eliminar al paciente " + selectedPatient.getName() + "?");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            try {
                PatientRepository.getPatients().removePatient(selectedPatient);
                refreshTable();
                showAlert("Eliminado", "Paciente eliminado correctamente.", Alert.AlertType.INFORMATION);
            } catch (IOException e) {
                showAlert("Error", "No se pudo eliminar el paciente del archivo.", Alert.AlertType.ERROR);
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
        String level = levelComboBox.getValue();


        Patient newPatient = new Patient(name, document, phone, level);
        PatientRepository.getPatients().addPatient(newPatient);
        showAlert("Registro exitoso", "Paciente registrado correctamente", Alert.AlertType.INFORMATION);
        refreshTable();
        clear();

    }

    private Patient selectedPatient;

    @FXML
    public void initialize() {
        patients = FXCollections.observableArrayList();
        ObservableList<String> levels = FXCollections.observableArrayList();
        levels.addAll("1", "2", "3");
        levelComboBox.setItems(levels);
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        documentColumn.setCellValueFactory(new PropertyValueFactory<>("document"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        levelColumn.setCellValueFactory(new PropertyValueFactory<>("level"));
        loadPatients();
        clientTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedPatient = newSelection;
                nameField.setText(selectedPatient.getName());
                documentField.setText(selectedPatient.getDocument());
                phoneField.setText(selectedPatient.getTelephone());
                levelComboBox.setValue(selectedPatient.getLevel());
            }
        });

    }

    public void loadPatients() {
        PatientRepository.getPatients();
        ArrayList<Patient> list = PatientRepository.getPatientsArray();
        if (list == null) {
            list = new ArrayList<>();
        }
        patients.setAll(PatientRepository.getPatientsArray());
        clientTable.setItems(patients);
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
        if(levelComboBox.getValue() == null){
            showAlert("Campo vacío", "Por favor ingrese el nivel.", Alert.AlertType.WARNING);
            return false;
        }
        return true;
    }

    public void refreshTable() {
        patients.setAll(PatientRepository.getPatientsArray());
        clientTable.setItems(FXCollections.observableArrayList(patients));
        clientTable.refresh();
    }

    public void clear(){
        nameField.clear();
        documentField.clear();
        phoneField.clear();
    }


    @FXML
    void onUpdateButton(ActionEvent event) {
        if (selectedPatient == null) {
            showAlert("Selección requerida", "Por favor seleccione un paciente para actualizar.", Alert.AlertType.WARNING);
            return;
        }
        if (!validateFields()) {
            return;
        }

        selectedPatient.setName(nameField.getText());
        selectedPatient.setDocument(documentField.getText());
        selectedPatient.setTelephone(phoneField.getText());
        selectedPatient.setLevel(levelComboBox.getValue());

        try {
            PatientRepository.getPatients().updateArchive();
            showAlert("Éxito", "El cliente ha sido actualizado correctamente.", Alert.AlertType.INFORMATION);
            refreshTable();
            clear();
        } catch (IOException e) {
            showAlert("Error", "No se pudo actualizar el archivo.", Alert.AlertType.ERROR);
        }
    }
}

