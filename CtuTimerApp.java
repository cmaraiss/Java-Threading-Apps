import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CtuTimerApp {

    private static volatile boolean isCounting = false;
    private static long count = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("CTU TIMER");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);

        JLabel timeLabel = new JLabel("TIME (in seconds).");
        JTextField timeTextField = new JTextField("0");
        timeTextField.setEditable(false);

        JButton startButton = new JButton("START TIMER");
        JButton stopButton = new JButton("STOP TIMER");

        // Start button action listener
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!isCounting) {
                    isCounting = true;
                    // Create and start a new thread for counting
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            while (isCounting) {
                                try {
                                    Thread.sleep(1000); // Sleep for 1 second
                                } catch (InterruptedException ex) {
                                    ex.printStackTrace();
                                }
                                count++;
                                SwingUtilities.invokeLater(new Runnable() {
                                    @Override
                                    public void run() {
                                        timeTextField.setText(String.valueOf(count));
                                    }
                                });
                            }
                        }
                    }).start();
                }
            }
        });

        // Stop button action listener
        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isCounting = false;
            }
        });

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(timeLabel);
        panel.add(timeTextField);
        panel.add(startButton);
        panel.add(stopButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}
