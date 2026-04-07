import javax.swing.*;
import java.awt.*;

public class CustomerPredictionApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Customer Insights Pro");
        frame.setSize(450, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        //  Input Panel //
        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 15));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField spendingField = new JTextField();
        JTextField visitsField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField tenureField = new JTextField();

        inputPanel.add(new JLabel("Monthly Spending (GHS):"));
        inputPanel.add(spendingField);
        inputPanel.add(new JLabel("Visits per Month:"));
        inputPanel.add(visitsField);
        inputPanel.add(new JLabel("Customer Age:"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("Tenure (Months):"));
        inputPanel.add(tenureField);

        //  Result Display (The "Visual" part) //
        JLabel resultLabel = new JLabel("Enter Data & Predict", SwingConstants.CENTER);
        resultLabel.setOpaque(true); // Allows background color
        resultLabel.setPreferredSize(new Dimension(450, 60));
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        resultLabel.setBackground(Color.LIGHT_GRAY );

        //  Buttons //
        JPanel btnPanel = new JPanel();
        JButton predictBtn = new JButton("Run Analysis");
        JButton resetBtn = new JButton("Reset");
        btnPanel.add(predictBtn);
        btnPanel.add(resetBtn);

        // Logic
        predictBtn.addActionListener(e -> {
            try {
                double spending = Double.parseDouble(spendingField.getText());
                int visits = Integer.parseInt(visitsField.getText());
                int age = Integer.parseInt(ageField.getText());
                int tenure = Integer.parseInt(tenureField.getText());

                if (tenure > 24 && spending > 400) {
                    resultLabel.setText("PLATINUM MEMBER");
                    resultLabel.setBackground(new Color(255, 215, 0)); // Gold
                } else if (visits >= 10 && spending > 500) {
                    resultLabel.setText("LOYAL CUSTOMER");
                    resultLabel.setBackground(new Color(144, 238, 144)); // Light Green
                } else if (visits == 0 || (tenure < 3 && visits < 1)) {
                    resultLabel.setText("HIGH CHURN RISK");
                    resultLabel.setBackground(new Color(255, 99, 71)); // Tomato Red
                    resultLabel.setForeground(Color.WHITE);
                } else {
                    resultLabel.setText("STANDARD CUSTOMER");
                    resultLabel.setBackground(Color.CYAN);
                    resultLabel.setForeground(Color.BLACK);
                }
            } catch (Exception ex) {
                resultLabel.setText("ERROR: Invalid Input");
                resultLabel.setBackground(Color.ORANGE);
            }
        });

        resetBtn.addActionListener(e -> {
            spendingField.setText(""); visitsField.setText("");
            ageField.setText(""); tenureField.setText("");
            resultLabel.setText("Enter Data & Predict");
            resultLabel.setBackground(Color.LIGHT_GRAY);
            resultLabel.setForeground(Color.BLACK);
        });


        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(btnPanel, BorderLayout.CENTER);
        frame.add(resultLabel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}