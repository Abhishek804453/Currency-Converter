package currencyconverter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Cconverter extends JFrame {

    public Cconverter() {
        initComponents();
    }

    private void initComponents() {

        JPanel panel = new JPanel();
        panel.setBackground(new Color(173, 216, 230)); // LightBlue
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Currency Converter");
        title.setFont(new Font("Verdana", Font.BOLD, 26));
        title.setForeground(new Color(75, 0, 130)); // Indigo
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblAmount = new JLabel("Amount:");
        lblAmount.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JTextField txtAmount = new JTextField();
        txtAmount.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JLabel lblFrom = new JLabel("From:");
        lblFrom.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JComboBox<String> comboFrom = new JComboBox<>(new String[] { "Dollar", "Indian Rupees", "Euro", "Pound" });
        comboFrom.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JLabel lblTo = new JLabel("To:");
        lblTo.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JComboBox<String> comboTo = new JComboBox<>(new String[] { "Indian Rupees", "Dollar", "Pound", "Euro" });
        comboTo.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JButton btnConvert = new JButton("Convert");
        btnConvert.setBackground(new Color(60, 179, 113)); // Green
        btnConvert.setForeground(Color.WHITE);
        btnConvert.setFont(new Font("Arial", Font.BOLD, 18));
        btnConvert.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnConvert.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(txtAmount.getText());
                double result = 0;
                String from = comboFrom.getSelectedItem().toString();
                String to = comboTo.getSelectedItem().toString();

                if (from.equals("Indian Rupees") && to.equals("Dollar"))
                    result = amount / 77.34;
                else if (from.equals("Dollar") && to.equals("Indian Rupees"))
                    result = amount * 77.34;
                else if (from.equals("Indian Rupees") && to.equals("Pound"))
                    result = amount / 94.46;
                else if (from.equals("Indian Rupees") && to.equals("Euro"))
                    result = amount / 80.36;
                else if (from.equals("Dollar") && to.equals("Euro"))
                    result = amount * 0.96;
                else if (from.equals("Dollar") && to.equals("Pound"))
                    result = amount * 0.82;
                else if (from.equals("Pound") && to.equals("Dollar"))
                    result = amount * 1.22;
                else if (from.equals("Pound") && to.equals("Euro"))
                    result = amount * 1.17;
                else if (from.equals("Pound") && to.equals("Indian Rupees"))
                    result = amount * 94.43;
                else if (from.equals("Euro") && to.equals("Indian Rupees"))
                    result = amount * 80.43;
                else if (from.equals("Euro") && to.equals("Dollar"))
                    result = amount * 1.04;
                else if (from.equals("Euro") && to.equals("Pound"))
                    result = amount * 0.85;
                else
                    result = amount; // same currency

                JOptionPane.showMessageDialog(this, "Converted Amount: " + result + " " + to);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Layout
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(title)
                .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(lblAmount)
                                .addComponent(lblFrom)
                                .addComponent(lblTo))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(txtAmount)
                                .addComponent(comboFrom)
                                .addComponent(comboTo)))
                .addComponent(btnConvert, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE));

        layout.setVerticalGroup(layout.createSequentialGroup()
                .addComponent(title)
                .addGap(20)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAmount)
                        .addComponent(txtAmount, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblFrom)
                        .addComponent(comboFrom, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblTo)
                        .addComponent(comboTo, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                .addGap(20)
                .addComponent(btnConvert, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE));

        add(panel);
        setTitle("Currency Converter");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Cconverter().setVisible(true));
    }
}
