package noorg.service;

import lombok.extern.slf4j.Slf4j;
import noorg.entities.User;
import noorg.util.FileUtils;
import noorg.util.JsonUtils;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

@Slf4j
public class UserService {


    private final String FILE_NAME = "users.json";

    public UserService() {

    }

    public List<User> getAllUsers() {
        try {
            return getAllUsersFromFile();
        } catch (Exception e) {
            log.error("Error while reading users from file", e);
            throw new RuntimeException(e);
        }
    }

    public void addUser(User user) {
        try {
            List<User> users = getAllUsersFromFile();
            if (users.stream().anyMatch(u -> u.getEmail().equals(user.getEmail()))) {
                throw new IllegalArgumentException("User with email " + user.getEmail() + " already exists");
            }
            users.add(user);
            FileUtils.saveToFile(FILE_NAME, JsonUtils.toJson(users));
        } catch (Exception e) {
            log.error("Error while adding user to file", e);
            throw new RuntimeException(e);
        }
    }

    public void removeUser(int userId) {
        try {
            List<User> users = getAllUsersFromFile();
            users.removeIf(user -> user.getId() == userId);
            FileUtils.saveToFile(FILE_NAME, JsonUtils.toJson(users));
        } catch (Exception e) {
            log.error("Error while removing user from file", e);
            throw new RuntimeException(e);
        }
    }

    public void updateUser(User user) {
        try {
            List<User> users = getAllUsersFromFile();
            users.removeIf(u -> u.getId() == user.getId());
            users.add(user);
            FileUtils.saveToFile(FILE_NAME, JsonUtils.toJson(users));
        } catch (Exception e) {
            log.error("Error while updating user in file", e);
            throw new RuntimeException(e);
        }
    }

    private List<User> getAllUsersFromFile() throws IOException {
        final Type userListType = new TypeToken<List<User>>() {}.getType();
        return Optional
                .of(FileUtils.readAllFile(FILE_NAME))
                .map(json -> JsonUtils.<List<User>>fromJson(json, userListType))
                .orElseGet(
                        ArrayList::new
                );
    }

}
