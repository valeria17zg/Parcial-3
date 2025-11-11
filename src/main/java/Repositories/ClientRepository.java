package Repositories;

import Models.Client;
import Models.User;

import java.io.*;
import java.util.ArrayList;

public class ClientRepository {
    private static ClientRepository instancia;
    private static ArrayList<Client> clients;

    private ClientRepository() {
        clients = new ArrayList<>();
        readArchive();
    }

    public static ClientRepository getClients(){
        if (instancia == null){
            instancia = new ClientRepository();
        }
        return instancia;
    }

    public static ArrayList<Client> getClientsArray(){
        return clients;
    }



    private void readArchive(){
        try {
            BufferedReader lector = new BufferedReader(new FileReader("src/main/java/txtUsers/clients.txt"));
            String linea = "";
            while ((linea = lector.readLine()) != null) {
                System.out.println("Línea leída: " + linea);
                String[] bloques = linea.split(",");
                if (bloques.length == 3) {
                    String name = bloques[0];
                    String document = bloques[1];
                    String phone = bloques[2];
                    clients.add(new Client(name, document, phone));
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("error al leer el archivo" + e.getMessage());
        }
    }

    public void addClient(Client client) throws IOException {
        clients.add(client);
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/clients.txt", true))){
            writer.write(client.getName() + "," + client.getDocument() + "," + client.getTelephone());
            writer.newLine();

        }catch (IOException e){
            System.out.print("Error al guardar el usuario en el archivo");
        }
    }

    public void removeClient(Client client) throws IOException {
        for (int i = 0; i < clients.size(); i++) {
            if (clients.get(i).getDocument().equals(client.getDocument())) {
                clients.remove(i);
                break;
            }
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/clients.txt", false))) {
            for (Client c : clients) {
                writer.write(c.getName() + "," + c.getDocument() + "," + c.getTelephone());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al reescribir el archivo", e);
        }
    }

    public void updateArchive() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/java/txtUsers/clients.txt"))) {
            for (Client c : clients) {
                writer.write(c.getName() + "," + c.getDocument() + "," + c.getTelephone());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al actualizar el archivo", e);
        }


    }


}
