package noorg;

import noorg.sections.UserSection;

import noorg.services.SoftwareService;
import java.util.Scanner;
import noorg.sections.UserService;


public class Client {

    public static void main(String[] args) {
        // Crea gli oggetti necessari
        Scanner scanner = new Scanner(System.in);  // Scanner per l'input dell'utente
        UserService userService = new UserService();  // Servizio per la gestione degli utenti
        SoftwareService softwareService = new SoftwareService();  // Servizio per la gestione del software

        // Crea l'oggetto UserSection con i 3 parametri richiesti
        UserSection userSection = new UserSection(scanner, userService, softwareService);

        // Avvia il ciclo di vita della sezione utente
        userSection.lifecycle();
    }
}
