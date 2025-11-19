package Models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Appointment {
    private UUID id;
    private String doctor;
    private String patient;
    private LocalDate date;
    private String hour;
    private double  price;

    public Appointment(String doctor, String patient, LocalDate date, String hour, double price) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.date = date;
        this.id = UUID.randomUUID();
        this.patient = patient;
        this.doctor = doctor;
        this.hour = hour;
        this.price = price;

    }

    public UUID getId() {
        return id;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public String getPatient() {
        return patient;
    }

    public void setPatient(String patient) {
        this.patient = patient;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getHour() {
        return hour;
    }

    public void setHour(String hour) {
        this.hour = hour;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", doctor='" + doctor + '\'' +
                ", patient='" + patient + '\'' +
                ", date=" + date +
                ", hour='" + hour + '\'' +
                ", price=" + price +
                '}';
    }
}
