

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Test database connection (optional)
        DatabaseConnection.testConnection();

        // Start GUI
        SwingUtilities.invokeLater(() -> new LibraryGUI());
    }
}