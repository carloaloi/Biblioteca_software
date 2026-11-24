package noorg.routehandlers;

import com.sun.net.httpserver.HttpExchange;
import noorg.entities.User;
import noorg.service.SequencesService;
import noorg.service.UserService;
import noorg.util.JsonUtils;

import java.util.List;
import java.util.Objects;

public class UserRouteHandler extends AbstractRoutHandler {

    public static final String PATH = "/users";
    private final UserService userService;

    public UserRouteHandler(UserService userService) {
        this.userService = Objects.requireNonNull(userService);
    }

    @Override
    protected void handleGet(HttpExchange exchange) {

        try {
            final List<User> users = userService.getAllUsers();
            final String response = JsonUtils.toJson(users);
            sendResponse(exchange, 200, response);
        } catch (Exception e) {
            sendResponse(exchange, 500, e.getMessage());
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange) {
        try {
            User utente = JsonUtils.fromJson(new String(exchange.getRequestBody().readAllBytes()), User.class);
            utente.setId(SequencesService.getNextUserSequence());
            userService.addUser(utente);
            String response = JsonUtils.toJson(utente);
            sendResponse(exchange, 201, response);
        } catch (Exception e) {
            sendResponse(exchange, 500, e.getMessage());
        }
    }

    @Override
    protected void handlePut(HttpExchange exchange) {
        //to do
    }

    @Override
    protected void handleDelete(HttpExchange exchange) {
        try {
            int userId = Integer.parseInt(exchange.getRequestURI().getPath().split("/")[2]);
            userService.removeUser(userId);
            sendResponse(exchange, 200, "User removed successfully");
        } catch (Exception e) {
            sendResponse(exchange, 500, e.getMessage());
        }
    }
}
