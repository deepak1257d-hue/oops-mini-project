

import javax.swing.*;
import java.awt.*;

public class LibraryGUI extends JFrame {
    private LibraryManager<Book> manager = new LibraryManager<>();
    private JTextField titleField, authorField, idField;
    private JTextArea displayArea;

    public LibraryGUI() {
        setTitle("📚 Book Lending System");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Book ID:"));
        idField = new JTextField();
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        JButton addBtn = new JButton("Add Book");
        JButton showBtn = new JButton("Show Books");
        JButton lendBtn = new JButton("Lend Book");

        inputPanel.add(addBtn);
        inputPanel.add(showBtn);

        add(inputPanel, BorderLayout.NORTH);

        displayArea = new JTextArea();
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(lendBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String title = titleField.getText();
                String author = authorField.getText();
                Book book = new Book(id, title, author);
                manager.addBook(book);
                displayArea.append("Added: " + book + "\n");
                titleField.setText("");
                authorField.setText("");
                idField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        });

        showBtn.addActionListener(e -> {
            displayArea.setText("");
            for (Book b : manager.getAllBooks()) {
                displayArea.append(b + "\n");
            }
        });

        lendBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Book ID to lend:"));
                manager.lendBook(id);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        manager.autoSaveThread();
        setVisible(true);
    }
}