package edu.distributedsystems.service;

import edu.distributedsystems.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private final Map<String, User> users = new HashMap<>();

    // add some dummy users
    public UserService() {
        users.put("1", new User("1", "Hulk", "hulk@gmail.com.com"));
        users.put("2", new User("2", "IronMan", "ironman@gmail.com"));
        users.put("3", new User("3", "Batman", "batman@gmail.com.com"));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public User getUserById(String id) {
        return users.get(id);
    }

    public User createUser(User user) {
        users.put(user.getId(), user);
        return user;
    }

    public User updateUser(String id, User user) {
        users.put(id, user);
        return user;
    }

    public void deleteUser(String id) {
        users.remove(id);
    }
}
