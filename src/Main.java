import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("🕹️ Beat The Buzzer");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Top panel for inputs
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JTextField hoursField = new JTextField("0", 3);
        JTextField minutesField = new JTextField("0", 3);
        JTextField secondsField = new JTextField("0", 3);

        inputPanel.add(new JLabel("Hours:"));
        inputPanel.add(hoursField);
        inputPanel.add(new JLabel("Minutes:"));
        inputPanel.add(minutesField);
        inputPanel.add(new JLabel("Seconds:"));
        inputPanel.add(secondsField);

        frame.add(inputPanel, BorderLayout.NORTH);

        // Center label for countdown
        JLabel timeDisplay = new JLabel("00:00:00", SwingConstants.CENTER);
        timeDisplay.setFont(new Font("Verdana", Font.BOLD, 60));
        timeDisplay.setForeground(Color.BLUE);
        timeDisplay.setBorder(new EmptyBorder(20, 20, 20, 20));
        frame.add(timeDisplay, BorderLayout.CENTER);

        // Bottom panel for buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton startButton = new JButton("Start");
        JButton pauseButton = new JButton("Pause");
        JButton resetButton = new JButton("Reset");

        // Button styling
        startButton.setBackground(Color.GREEN);
        startButton.setForeground(Color.WHITE);
        pauseButton.setBackground(Color.ORANGE);
        pauseButton.setForeground(Color.WHITE);
        resetButton.setBackground(Color.RED);
        resetButton.setForeground(Color.WHITE);

        buttonPanel.add(startButton);
        buttonPanel.add(pauseButton);
        buttonPanel.add(resetButton);

        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Timer variables
        final Timer[] timer = new Timer[1];
        final int[] totalSeconds = new int[1];
        final boolean[] isPaused = {false};

        // Start button action
        startButton.addActionListener(e -> {
            try {
                int hours = Integer.parseInt(hoursField.getText());
                int minutes = Integer.parseInt(minutesField.getText());
                int seconds = Integer.parseInt(secondsField.getText());
                totalSeconds[0] = hours * 3600 + minutes * 60 + seconds;

                if (timer[0] != null && timer[0].isRunning()) {
                    timer[0].stop(); // reset previous timer
                }

                timer[0] = new Timer(1000, null);
                timer[0].addActionListener(new ActionListener() {
                    int secondsLeft = totalSeconds[0];

                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (!isPaused[0]) {
                            if (secondsLeft >= 0) {
                                int h = secondsLeft / 3600;
                                int m = (secondsLeft % 3600) / 60;
                                int s = secondsLeft % 60;
                                timeDisplay.setText(String.format("%02d:%02d:%02d", h, m, s));

                                // Change color in last 10 seconds
                                if (secondsLeft <= 10) {
                                    timeDisplay.setForeground(Color.RED);
                                } else {
                                    timeDisplay.setForeground(Color.BLUE);
                                }

                                secondsLeft--;
                            } else {
                                ((Timer) e.getSource()).stop();
                                JOptionPane.showMessageDialog(frame, "⏰ Time's Up!");
                                timeDisplay.setForeground(Color.BLUE);
                            }
                        }
                    }
                });
                timer[0].start();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
            }
        });

        // Pause button action
        pauseButton.addActionListener(e -> {
            if (timer[0] != null) {
                isPaused[0] = !isPaused[0]; // toggle pause
                pauseButton.setText(isPaused[0] ? "Resume" : "Pause");
            }
        });

        // Reset button action
        resetButton.addActionListener(e -> {
            if (timer[0] != null) {
                timer[0].stop();
            }
            timeDisplay.setText("00:00:00");
            hoursField.setText("0");
            minutesField.setText("0");
            secondsField.setText("0");
            timeDisplay.setForeground(Color.BLUE);
            pauseButton.setText("Pause");
            isPaused[0] = false;
        });

        frame.setVisible(true);
    }
}
