/**
 * The User class stores the currently logged-in user's information, such as their username and the file path to their avatar image.
 * This class provides static methods to set and retrieve the username and avatar path,
 * allowing other parts of the application to easily access the current user's details.
 */
public class User {
    private static String username;
    private static String avatarPath;

    /**
     * Sets the username and avatar path for the currently logged-in user.
     *
     * @param username The username of the user.
     * @param avatarPath The file path to the user's avatar image.
     */
    public static void setUser(String username, String avatarPath) {
        User.username = username;
        User.avatarPath = avatarPath;
    }

    /**
     * Retrieves the username of the currently logged-in user.
     *
     * @return The username of the user.
     */
    public static String getUsername() {
        return username;
    }

    /**
     * Retrieves the file path to the avatar image of the currently logged-in user.
     *
     * @return The file path to the user's avatar image.
     */
    public static String getAvatarPath() {
        return avatarPath;
    }
}