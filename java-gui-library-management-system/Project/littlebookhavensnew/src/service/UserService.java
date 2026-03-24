package service;

import model.User;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<User> users;

    public UserService() {
        users = new ArrayList<>();
        // Add default manager account
        users.add(new User("Manager", "manager", "manager123", "manager"));
        users.add(new User("Cashier One", "cashier1", "cashier123", "Cashier"));
    }

    public User validateUser(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public boolean addUser(User user) {
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return false; // username already exists
            }
        }
        users.add(user);
        return true;
    }

    public List<User> getUsers() {
        return users;
    }
}
