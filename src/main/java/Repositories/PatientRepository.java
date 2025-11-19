package Repositories;

import Models.Patient;
import Models.User;

import java.io.*;
import java.util.ArrayList;

public class PatientRepository {
    private static PatientRepository instancia;
    private static ArrayList<Patient> patients;

    private PatientRepository() {
        patients = new ArrayList<>();
        readArchive();
    }

    public static PatientRepository getPatients(){
        if (instancia == null){
            instancia = new PatientRepository();
        }
        return instancia;
    }

    public static ArrayList<Patient> getPatientsArray(){
        return patients;
    }



    private void readArchive(){
        try {
            BufferedReader lector = new BufferedReader(new FileReader("src/main/java/txtUsers/patients.txt"));
            String linea = "";
            while ((linea = lector.readLine()) != null) {
                System.out.println("Línea leída: " + linea);
                String[] bloques = linea.split(",");
                if (bloques.length == 4) {
                    String name = bloques[0];
                    String document = bloques[1];
                    String phone = bloques[2];
                    String level = bloques[3];
                        patients.add(new Patient(name, document, phone, level));
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("error al leer el archivo" + e.getMessage());
        }
    }

    public void addPatient(Patient patient) throws IOException {
        patients.add(patient);
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/patients.txt", true))){
            writer.write(patient.getName() + "," + patient.getDocument() + "," + patient.getTelephone() + "," + patient.getLevel());
            writer.newLine();

        }catch (IOException e){
            System.out.print("Error al guardar el usuario en el archivo");
        }
    }

    public void removePatient(Patient patient) throws IOException {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getDocument().equals(patient.getDocument())) {
                patients.remove(i);
                break;
            }
        }
        updateArchive();
    }

    public void updateArchive() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/patients.txt"))) {
            for (Patient c : patients) {
                writer.write(c.getName() + "," + c.getDocument() + "," + c.getTelephone() + "," + c.getLevel());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al actualizar el archivo", e);
        }


    }


}
