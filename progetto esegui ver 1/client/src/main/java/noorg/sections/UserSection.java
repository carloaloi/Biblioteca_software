package noorg.sections;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.util.Scanner;
import noorg.services.SoftwareService;

public class UserSection extends AbstractSection {

    private final UserService userService;
    private final SoftwareService softwareService;

    public UserSection(Scanner scanner, UserService userService, SoftwareService softwareService) {
        super(scanner);
        this.userService = userService;
        this.softwareService = softwareService;
    }

    @Override
    public void showMenu() {
        System.out.println(" ");
        System.out.println("User Section");
        System.out.println("1. Add User");
        System.out.println("2. Remove User");
        System.out.println("3. Update User");
        System.out.println("4. View All Users");
        System.out.println("5. Upload Software");
        System.out.println("6. Download Software");
        System.out.println("7. View All Software");  // Questa è la nuova voce
        System.out.println("8. Exit User Section");
        System.out.println(" ");
        System.out.print("Enter your choice: ");
    }

    @Override
    public void lifecycle() {
        int choice = 0;

        while (choice != 8) {  // Modificato da 7 a 8 per gestire il nuovo ciclo
            showMenu();  // Mostra il menu aggiornato
            choice = scanner.nextInt();
            scanner.nextLine(); // Consuma la nuova linea

            switch (choice) {
                case 1:
                    try {
                        userService.addUser(scanner);
                    } catch (MalformedURLException | URISyntaxException e) {
                        System.out.println("Error adding user: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        userService.removeUser(scanner);
                    } catch (RuntimeException e) {
                        System.out.println("Error removing user: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        userService.updateUser(scanner);
                    } catch (URISyntaxException | RuntimeException e) {
                        System.out.println("Error updating user: " + e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        userService.viewAllUsers();
                    } catch (RuntimeException e) {
                        System.out.println("Error viewing users: " + e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        softwareService.uploadSoftware(scanner);
                    } catch (RuntimeException e) {
                        System.out.println("Error uploading software: " + e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        softwareService.downloadSoftware(scanner);
                    } catch (RuntimeException e) {
                        System.out.println("Error downloading software: " + e.getMessage());
                    }
                    break;
                case 7:
                    try {
                        softwareService.listAllSoftware();  // Metodo che elenca tutti i software
                    } catch (RuntimeException e) {
                        System.out.println("Error listing all software: " + e.getMessage());
                    }
                    break;
                case 8:
                    System.out.println("Exiting User Section");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

