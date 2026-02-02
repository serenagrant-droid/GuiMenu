import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MenuGUIApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuGUIApp().createGUI());
    }

    private void createGUI() {

        // Main frame
        JFrame frame = new JFrame("Menu Application");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Text box
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane);

        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        menuBar.add(menu);

        // Menu items
        JMenuItem dateTimeItem = new JMenuItem("Print Date & Time");
        JMenuItem saveToFileItem = new JMenuItem("Save Text to File");
        JMenuItem changeColorItem = new JMenuItem("Random Green Background");
        JMenuItem exitItem = new JMenuItem("Exit Program");

        menu.add(dateTimeItem);
        menu.add(saveToFileItem);
        menu.add(changeColorItem);
        menu.add(exitItem);

        frame.setJMenuBar(menuBar);

        // 1. Print date/time into text box
        dateTimeItem.addActionListener(e -> {
            String dateTime = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            textArea.append("Current Date & Time: " + dateTime + "\n");
        });

        // 2. Save text box contents to log.txt
        saveToFileItem.addActionListener(e -> {
            try (FileWriter writer = new FileWriter("log.txt")) {
                writer.write(textArea.getText());
                JOptionPane.showMessageDialog(frame, "Saved to log.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error writing to file.");
            }
        });

        // 3. Change background to random green hue
        changeColorItem.addActionListener(e -> {
            Random rand = new Random();
            int green = 100 + rand.nextInt(156); // random green hue
            Color randomGreen = new Color(0, green, 0);
            frame.getContentPane().setBackground(randomGreen);

            textArea.append("Background changed to green hue: " + green + "\n");
        });

        // 4. Exit program
        exitItem.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }
}
