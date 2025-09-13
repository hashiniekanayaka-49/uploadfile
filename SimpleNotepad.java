import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class SimpleNotepad extends JFrame implements ActionListener {
    // Components
    private JTextArea textArea;
    private JFileChooser fileChooser;

    public SimpleNotepad() {
        // Frame settings
        setTitle("Simple Notepad");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Text area with scroll
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // File chooser
        fileChooser = new JFileChooser();

        // Menu bar
        JMenuBar menuBar = new JMenuBar();

        // ---------------- File Menu ----------------
        JMenu fileMenu = new JMenu("File");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        exitItem.addActionListener(this);

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // ---------------- Edit Menu ----------------
        JMenu editMenu = new JMenu("Edit");
        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");

        cutItem.addActionListener(this);
        copyItem.addActionListener(this);
        pasteItem.addActionListener(this);

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        // ---------------- Help Menu ----------------
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");

        aboutItem.addActionListener(this);
        helpMenu.add(aboutItem);

        // ---------------- Format Menu (Optional) ----------------
        JMenu formatMenu = new JMenu("Format");
        JMenuItem fontItem = new JMenuItem("Change Font");
        JMenuItem colorItem = new JMenuItem("Change Color");

        fontItem.addActionListener(this);
        colorItem.addActionListener(this);

        formatMenu.add(fontItem);
        formatMenu.add(colorItem);

        // Add menus to bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(helpMenu);

        // Set menu bar
        setJMenuBar(menuBar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            // ---------- File Menu ----------
            case "Open":
                int openResult = fileChooser.showOpenDialog(this);
                if (openResult == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                        textArea.setText(""); // clear previous text
                        String line;
                        while ((line = br.readLine()) != null) {
                            textArea.append(line + "\n");
                        }
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(this, "Error opening file", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                break;

            case "Save":
                int saveResult = fileChooser.showSaveDialog(this);
                if (saveResult == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                        bw.write(textArea.getText());
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(this, "Error saving file", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                break;

            case "Exit":
                System.exit(0);
                break;

            // ---------- Edit Menu ----------
            case "Cut":
                textArea.cut();
                break;

            case "Copy":
                textArea.copy();
                break;

            case "Paste":
                textArea.paste();
                break;

            // ---------- Help Menu ----------
            case "About":
                JOptionPane.showMessageDialog(this,
                        "Simple Notepad\nCreated by: Your Name\nID: YourID",
                        "About",
                        JOptionPane.INFORMATION_MESSAGE);
                break;

            // ---------- Format Menu ----------
            case "Change Font":
                String[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
                String selectedFont = (String) JOptionPane.showInputDialog(this,
                        "Choose Font:", "Font Selector",
                        JOptionPane.PLAIN_MESSAGE, null,
                        fonts, textArea.getFont().getFamily());
                if (selectedFont != null) {
                    textArea.setFont(new Font(selectedFont, Font.PLAIN, 16));
                }
                break;

            case "Change Color":
                Color chosenColor = JColorChooser.showDialog(this, "Choose Text Color", textArea.getForeground());
                if (chosenColor != null) {
                    textArea.setForeground(chosenColor);
                }
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimpleNotepad notepad = new SimpleNotepad();
            notepad.setVisible(true);
        });
    }
}
