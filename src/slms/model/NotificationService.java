package slms.model;

import java.util.ArrayList;

public class NotificationService {

    private ArrayList<User> users;

    public NotificationService() {
        users = new ArrayList<User>();
    }

    public void registerUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public void notifyUsers(String message) {
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            u.update(message);
        }
    }
}
