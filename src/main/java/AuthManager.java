import java.util.ArrayList;

public class AuthManager {

    public static ArrayList<User> register(
            ArrayList<User> users,
            String firstName,
            String lastName,
            String email,
            String gender,
            String password
    ) {
        CheckAccount.checkUniqueEmail(email, users);
        User newUser = new User(firstName, lastName, email, gender, password);

        ArrayList<User> base = (users == null) ? new ArrayList<>() : users;
        ArrayList<User> updated = new ArrayList<>(base);
        updated.add(newUser);

        return updated;
    }

    public static User login(ArrayList<User> users, String email, String password) {
        if (users == null || users.isEmpty()) {
            throw new IllegalArgumentException("No registered users yet.");
        }
        if (email == null || email.isBlank() || password == null) {
            throw new IllegalArgumentException("Email and password are required.");
        }

        for (User user : users) {
            if (user == null || user.getEmail() == null || user.getPassword() == null) {
                continue;
            }
            if (user.getEmail().equalsIgnoreCase(email.trim()) && user.getPassword().equals(password)) {
                return user;
            }
        }

        throw new IllegalArgumentException("Invalid email or password.");
    }
}