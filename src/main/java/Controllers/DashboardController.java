package Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.Objects;

public class DashboardController {

    @FXML
    private AnchorPane body;

    @FXML
    private AnchorPane dashboard;

    @FXML
    private Button depositButton;

    @FXML
    private Button homeButton;

    @FXML
    private AnchorPane menu;

    @FXML
    private Button transferButton;

    @FXML
    private Button withdrawButton;

    @FXML
    void onBalanceButton(ActionEvent event) {

    }

    @FXML
    void onClientsButton(ActionEvent event) throws IOException {
        AnchorPane secondFXML = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bancouq_proyectofinal/RegisterPatients.fxml")));
        body.getChildren().setAll(secondFXML);
        secondFXML.toFront();
    }

    @FXML
    void onProductButton(ActionEvent event) throws IOException {
        AnchorPane secondFXML = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bancouq_proyectofinal/RegisterDoctors.fxml")));
        body.getChildren().setAll(secondFXML);
        secondFXML.toFront();
    }


    @FXML
    void onSalesButton(ActionEvent event) throws IOException {
        AnchorPane secondFXML = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bancouq_proyectofinal/Appointments.fxml")));
        body.getChildren().setAll(secondFXML);
        secondFXML.toFront();
    }


    @FXML
    void onHomeButton(ActionEvent event) throws IOException {
        home();
    }

    private void home() throws IOException {
        AnchorPane secondFXML = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bancouq_proyectofinal/Dashboard.fxml")));
        dashboard.getChildren().setAll(secondFXML);
    }


}
