package speezy.model;

public class UserManager {

    private User currentUser;

    public void login(String username) {
        this.currentUser = new User(username);
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}