package Repositories;

import Models.Doctor;

import java.io.*;
import java.util.ArrayList;

public class DoctorRepository {
    private static DoctorRepository instancia;
    private static ArrayList<Doctor> doctors;

    private DoctorRepository() {
        doctors = new ArrayList<>();
        readArchive();
    }

    public static DoctorRepository getDoctors() {
        if (instancia == null) {
            instancia = new DoctorRepository();
        }
        return instancia;
    }

    public static ArrayList<Doctor> getDoctorsArray() {
        return doctors;
    }

    private void readArchive() {
        try (BufferedReader lector = new BufferedReader(new FileReader("src/main/java/txtUsers/doctors.txt"))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] bloques = linea.split(",");
                if (bloques.length == 3) {
                    String name = bloques[0];
                    String document = bloques[1];
                    String phone = bloques[2];
                    doctors.add(new Doctor(name, document, phone));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo de doctores: " + e.getMessage());
        }
    }

    public void addDoctor(Doctor doctor) throws IOException {
        doctors.add(doctor);
        updateArchive();
    }

    public void removeDoctor(Doctor doctor) throws IOException {
        doctors.removeIf(d -> d.getDocument().equals(doctor.getDocument()));
        updateArchive();
    }

    public void updateArchive() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/doctors.txt"))) {
            for (Doctor d : doctors) {
                writer.write(d.getName() + "," + d.getDocument() + "," + d.getTelephone());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al actualizar el archivo de doctores", e);
        }
    }
}