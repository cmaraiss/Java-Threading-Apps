import javax.swing.*;
import java.awt.*;

public class CounterSimulator {

    private int counter = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CounterSimulator().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Counter Simulator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        JLabel inputLabel = new JLabel("ENTER VALUE.");
        JTextField inputField = new JTextField(10);
        JButton countButton = new JButton("COUNT");
        JLabel resultLabel = new JLabel("RESULT: 0");

        countButton.addActionListener(event -> {
            try {
                int inputValue = Integer.parseInt(inputField.getText());

                // Initialize counter before threads
                counter = 0;

                // Create and start threads
                Thread thread1 = new Thread(() -> incrementCounter(inputValue));
                Thread thread2 = new Thread(() -> incrementCounter(inputValue));

                thread1.start();
                thread2.start();

                // Wait for both threads to finish in a background thread to avoid blocking UI
                new Thread(() -> {
                    try {
                        thread1.join();
                        thread2.join();
                        SwingUtilities.invokeLater(() -> resultLabel.setText("RESULT: " + counter));
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }).start();

            } catch (NumberFormatException e) {
                resultLabel.setText("Please enter a valid integer.");
            }
        });

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(inputLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(inputField);
        panel.add(Box.createVerticalStrut(5));
        panel.add(countButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(resultLabel);

        frame.add(panel);
        frame.setVisible(true);
    }

    private synchronized void incrementCounter(int value) {
        for (int i = 0; i < value; i++) {
            counter++;
        }
    }
}
