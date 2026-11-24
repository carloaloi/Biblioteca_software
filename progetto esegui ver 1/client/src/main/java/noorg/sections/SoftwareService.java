package noorg.services;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class SoftwareService {

    // Mappa per associare l'ID numerico del software al nome del file
    private Map<String, String> softwareMap = new HashMap<>();
    private int currentId = 1;  // ID numerico che inizierà da 01

    // Metodo per caricare un software da un link e assegnargli un ID numerico crescente
    public void uploadSoftware(Scanner scanner) {
        System.out.print("Enter the URL of the software to upload: ");
        String softwareURL = scanner.nextLine();

        try {
            // Creiamo un oggetto URL con il link fornito
            URL url = new URL(softwareURL);
            String fileName = Paths.get(url.getPath()).getFileName().toString();

            // Creiamo un file nella cartella di upload
            File targetFile = new File("uploads/" + fileName);

            // Scarica il file dal link
            try (InputStream in = url.openStream(); FileOutputStream out = new FileOutputStream(targetFile)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }

                // Assegna un ID numerico al software
                String softwareId = String.format("%02d", currentId++);

                // Aggiungi l'ID numerico e il nome del file alla mappa
                softwareMap.put(softwareId, fileName);

                System.out.println("Software uploaded successfully from the URL: " + softwareURL);
                System.out.println("The software ID is: " + softwareId);
            }
        } catch (IOException e) {
            System.out.println("Error uploading software from URL: " + e.getMessage());
        }
    }

    // Metodo per scaricare un software basato sull'ID
    public void downloadSoftware(Scanner scanner) {
        System.out.print("Enter the software ID to download: ");
        String softwareId = scanner.nextLine();

        // Verifica se l'ID esiste nella mappa
        if (softwareMap.containsKey(softwareId)) {
            String fileName = softwareMap.get(softwareId);
            File file = new File("uploads/" + fileName);

            if (file.exists() && file.isFile()) {
                // Restituisce il link per il download del software
                String fileDownloadURL = "http://example.com/uploads/" + fileName;
                System.out.println("Download link for the software: " + fileDownloadURL);
            } else {
                System.out.println("File not found for the given software ID.");
            }
        } else {
            System.out.println("Software ID not found.");
        }
    }

    // Metodo per visualizzare tutti i software disponibili con i rispettivi ID
    public void listAllSoftware() {
        if (softwareMap.isEmpty()) {
            System.out.println("No software available.");
        } else {
            System.out.println("List of all available software:");
            for (Map.Entry<String, String> entry : softwareMap.entrySet()) {
                System.out.println("ID: " + entry.getKey() + " | File: " + entry.getValue());
            }
        }
    }
}
