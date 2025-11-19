package Repositories;

import Models.Appointment;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class AppointmentRepository {
    private static AppointmentRepository instancia;
    private static ArrayList<Appointment> appointments;

    private AppointmentRepository() {
        appointments = new ArrayList<>();
        readArchive();
    }

    public static AppointmentRepository getSales(){
        if (instancia == null){
            instancia = new AppointmentRepository();
        }
        return instancia;
    }

    public static ArrayList<Appointment> getSalesArray(){
        return appointments;
    }



    private void readArchive(){
        try {
            BufferedReader lector = new BufferedReader(new FileReader("src/main/java/txtUsers/appointments.txt"));
            String linea = "";
            while ((linea = lector.readLine()) != null) {
                System.out.println("Línea leída: " + linea);
                String[] bloques = linea.split(",");
                if (bloques.length == 5) {
                    String patient = bloques[0];
                    String doctor = bloques[1];
                    LocalDate date = LocalDate.parse(bloques[2]);
                    String hour = bloques[3];
                    double price = Double.parseDouble(bloques[4]);
                    appointments.add(new Appointment(patient, doctor, date, hour, price));
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("error al leer el archivo" + e.getMessage());
        }
    }

    public void addSale(Appointment appointment) throws IOException {
        appointments.add(appointment);
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/appointments.txt", true))){
            writer.write(appointment.getPatient() + "," + appointment.getDoctor() + "," + appointment.getDate() + "," + appointment.getHour() + "," + appointment.getPrice());
            writer.newLine();

        }catch (IOException e){
            System.out.print("Error al guardar el usuario en el archivo");
        }
    }


}
