package Controllers;

import Models.Appointment;
import Models.Doctor;
import Models.Patient;
import Models.User;
import Repositories.DoctorRepository;
import Repositories.PatientRepository;
import Repositories.AppointmentRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

public class AppointmentController {

    @FXML
    private ComboBox<Double> boxPrice;

    @FXML
    private DatePicker datePicker;


    @FXML
    private ComboBox<String> boxHour;



    @FXML
    private ComboBox<Patient> boxClient;

    @FXML
    private ComboBox<Doctor> boxProduct;

    @FXML
    private TableColumn<Appointment, String> clientColumn;

    @FXML
    private Label clientLabel;

    @FXML
    private TableColumn<Appointment, String> cuantityColumn;

    @FXML
    private Label dateLabel;


    @FXML
    private TableColumn<Appointment, UUID> idColumn;

    @FXML
    private TableColumn<Appointment, Double> priceColumn;

    @FXML
    private Label priceLabel;

    @FXML
    private Label priceLabel1;

    @FXML
    private TableColumn<Appointment, String> productColumn;

    @FXML
    private Label productLabel;

    @FXML
    private Label quantityLabel;

    @FXML
    private Button registerButton;

    @FXML
    private AnchorPane registerClients;

    @FXML
    private TableView<Appointment> salesTable;

    @FXML
    private TableColumn<Appointment, LocalDate> dateColumn;

    @FXML
    private Label showDateLabel;

    @FXML
    private Label showFinalPriceLabel;

    @FXML
    private Label showPriceLabel;

    @FXML
    private TextField quantityField;

    private AppointmentRepository appointmentRepository;
    private ObservableList<Appointment> appointments;

    ArrayList<Patient> patients;
    ArrayList<Doctor> doctors;


    @FXML
    public void initialize() {
        ObservableList<String> hours = FXCollections.observableArrayList();
        for (int i = 8; i <= 17; i++) {
            hours.add(String.format("%02d:00", i));
        }
        boxHour.setItems(hours);
        PatientRepository.getPatients();
        DoctorRepository.getDoctors();
        patients = PatientRepository.getPatientsArray();
        doctors = DoctorRepository.getDoctorsArray();
        appointmentRepository = AppointmentRepository.getSales();
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        clientColumn.setCellValueFactory(new PropertyValueFactory<>("patient"));
        productColumn.setCellValueFactory(new PropertyValueFactory<>("doctor"));
        cuantityColumn.setCellValueFactory(new PropertyValueFactory<>("hour"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        loadPatients();
        loadDoctors();
        loadSales();

    }

    private void loadPatients() {
        ArrayList<Patient> list = PatientRepository.getPatientsArray();

        if (list == null) {
            list = new ArrayList<>(); // ← evita el NullPointer
        }
        ObservableList<Patient> patients1 = FXCollections.observableArrayList(list);
        boxClient.setItems(patients1);
    }

    private void loadDoctors() {
        ArrayList<Doctor> list = DoctorRepository.getDoctorsArray();

        if (list == null) {
            list = new ArrayList<>();
        }
        ObservableList<Doctor> doctors1 = FXCollections.observableArrayList(list);
        boxProduct.setItems(doctors1);
    }


    public void loadSales() {
        ArrayList<Appointment> salesArray = AppointmentRepository.getSalesArray();
        appointments = FXCollections.observableArrayList(salesArray);
        salesTable.setItems(appointments);
    }


    @FXML
    void onBoxClient(ActionEvent event) {
        Patient selected = boxClient.getValue();
        if (selected == null) return;

        ObservableList<Double> prices = FXCollections.observableArrayList();

        switch (selected.getLevel()) {
            case "1" : {
                prices.add(20000.0);
                prices.add(25000.0);
                prices.add(30000.0);
                break;
            }
            case "2" : {
                prices.add(30000.0);
                prices.add(35000.0);
                prices.add(40000.0);
                break;
            }
            case "3" : {
                prices.add(40000.0);
                prices.add(45000.0);
                prices.add(50000.0);
                break;
            }
            default : {
                break;
            }
        }

        boxPrice.setItems(prices);
    }

    @FXML
    void onBoxProduct(ActionEvent event) {

    }

    @FXML
    void onRegisterButton(ActionEvent event) throws IOException {
        Patient selectedPatient = boxClient.getValue();
        Doctor selectedDoctor = boxProduct.getValue();
        String patient = (selectedPatient != null) ? selectedPatient.getName() : "";
        String doctor = (selectedDoctor != null) ? selectedDoctor.getName() : "";
        LocalDate date = datePicker.getValue();
        String hour = boxHour.getValue();
        double price = boxPrice.getValue();

        Appointment newAppointment = new Appointment(patient, doctor, date, hour, price);
        appointmentRepository.addSale(newAppointment);
        loadSales();
    }

    @FXML
    void onBoxPrice(ActionEvent event) {
    }

}
