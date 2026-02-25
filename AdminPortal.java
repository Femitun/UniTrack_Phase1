// AdminPortal.java
import javax.swing.*; // Import the Swing library
import java.awt.*;    // Import Layout managers

// Inheriting from JFrame means AdminPortal IS-A Window
public class AdminPortal extends JFrame {

    // Components (The inputs)
    private JTextField nameField;
    private JTextField matricField;
    private JButton saveButton;

    public AdminPortal() {
        // Window Setup
        setTitle("UniTrack Admin Portal");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout()); // Simple layout: puts items side-by-side

        // Create Components 
        JLabel nameLabel = new JLabel("Student Name:");
        nameField = new JTextField(20); // 20 columns wide

        JLabel matricLabel = new JLabel("Matric No:");
        matricField = new JTextField(20);

        saveButton = new JButton("Save Student");

        // Add them to the Window
        add(nameLabel);
        add(nameField);
        add(matricLabel);
        add(matricField);
        add(saveButton);

        // Make it visible
        setVisible(true);
    }

    public static void main(String[] args) {
        new AdminPortal(); // Run the app
    }
}