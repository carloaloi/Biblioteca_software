package noorg.sections;

import com.google.gson.Gson;
import noorg.entities.User;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class UserService {

    private static final String BASE_URL = "http://localhost:8000/users";

    public User addUser(Scanner scanner) throws MalformedURLException, URISyntaxException {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        System.out.print("Enter user email: ");
        String email = scanner.nextLine();
        System.out.print("Enter user password: ");
        String password = scanner.nextLine();

        Gson gson = new Gson();
        String json = gson.toJson(new User(name, email, password));
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URL(BASE_URL).toURI())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200 || response.statusCode() == 201) {
                System.out.println("User successfully added");
                return gson.fromJson(response.body(), User.class);
            } else {
                System.out.println(response.body());
                return null;
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void removeUser(Scanner scanner) {
        System.out.print("Enter user id: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                System.out.println("User successfully removed");
            } else {
                System.out.println(response.body());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateUser(Scanner scanner) throws URISyntaxException {
        System.out.println("Enter user id to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.println("Enter new name: ");
        String name = scanner.nextLine();
        System.out.println("Enter new email: ");
        String email = scanner.nextLine();
        System.out.println("Enter new password: ");
        String password = scanner.nextLine();

        User updatedUser = new User(name, email, password);
        Gson gson = new Gson();
        String json = gson.toJson(updatedUser);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                System.out.println("User successfully updated");
            } else {
                System.out.println(response.body());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void viewAllUsers() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();
        try {
            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                Gson gson = new Gson();
                User[] users = gson.fromJson(response.body(), User[].class);
                System.out.println("\nUser List:");
                for (User user : users) {
                    System.out.println("ID: " + user.getId() + ", Name: " + user.getName() + ", Email: " + user.getEmail());
                }
            } else {
                System.out.println(response.body());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
