package qtc;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collections;

// Saves accounts in a text file (no SQL). Each line is: username,password
// Note: passwords are plain text to keep this simple. Don't use real passwords.
public class UserStore {
    private static final Path FILE = Paths.get("users.txt");

    // Returns true if the username is already taken
    public static boolean userExists(String username) throws IOException {
        return findPassword(username) != null;
    }

    // Returns true if the username and password match
    public static boolean login(String username, String password) throws IOException {
        return password.equals(findPassword(username));
    }

    public static void register(String username, String password) throws IOException {
        Files.write(FILE, Collections.singletonList(username + "," + password),
                StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    private static String findPassword(String username) throws IOException {
        if (!Files.exists(FILE)) {
            return null;
        }
        for (String line : Files.readAllLines(FILE, StandardCharsets.UTF_8)) {
            String[] parts = line.split(",", 2);
            if (parts.length == 2 && parts[0].equalsIgnoreCase(username)) {
                return parts[1];
            }
        }
        return null;
    }
}
