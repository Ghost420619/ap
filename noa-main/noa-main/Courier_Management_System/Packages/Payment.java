package Packages;

import javax.swing.*;
import java.awt.*;

public class Payment {
    private int payment;
    private String paymentMethod;
    private Information info;

    public Payment(Information info) {
        this.info = info;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public final void PM() {
        // Modal dialog setup
        JDialog dialog = new JDialog((Frame) null, "Payment", true);
        dialog.setSize(400, 350);
        dialog.setLayout(new GridLayout(6, 1, 10, 10));
        dialog.getContentPane().setBackground(Color.BLACK);

        // bill display
        int expectedAmount = info.T();
        JLabel billLabel = new JLabel("💰 Your total bill is: " + expectedAmount + " TK");
        billLabel.setHorizontalAlignment(SwingConstants.CENTER);
        billLabel.setForeground(Color.GREEN);
        billLabel.setFont(new java.awt.Font("Courier", java.awt.Font.BOLD, 14));

        // payment method label
        JLabel methodLabel = new JLabel("Select Payment Method:");
        methodLabel.setForeground(Color.GREEN);
        methodLabel.setFont(new java.awt.Font("Courier", java.awt.Font.BOLD, 14));

        // dropdown for payment method
        String[] methods = {"Bkash", "Nogod", "Rocket", "Cash"};
        JComboBox<String> methodBox = new JComboBox<>(methods);
        methodBox.setBackground(Color.BLACK);
        methodBox.setForeground(Color.GREEN);
        methodBox.setFont(new java.awt.Font("Courier", java.awt.Font.PLAIN, 14));

        // payment amount label
        JLabel amountLabel = new JLabel("Enter Payment Amount:");
        amountLabel.setForeground(Color.GREEN);
        amountLabel.setFont(new java.awt.Font("Courier", java.awt.Font.BOLD, 14));

        // payment amount input
        JTextField amountField = new JTextField();
        amountField.setBackground(Color.BLACK);
        amountField.setForeground(Color.GREEN);
        amountField.setFont(new java.awt.Font("Courier", java.awt.Font.PLAIN, 14));

        // submit button
        JButton payButton = new JButton("Pay Now");
        payButton.setBackground(Color.BLACK);
        payButton.setForeground(Color.GREEN);
        payButton.setFocusPainted(false);
        payButton.setFont(new java.awt.Font("Courier", java.awt.Font.BOLD, 14));

        // button action
        payButton.addActionListener(e -> {
            paymentMethod = (String) methodBox.getSelectedItem();

            try {
                payment = Integer.parseInt(amountField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog,
                        "❌ Invalid input. Payment must be a number.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (payment == expectedAmount) {
                JOptionPane.showMessageDialog(dialog,
                        "✅ Payment Completed using " + paymentMethod + "!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog,
                        "❌ Invalid payment amount!\nPlease pay the full amount: " + expectedAmount + " TK",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // add components to frame
        dialog.add(billLabel);
        dialog.add(methodLabel);
        dialog.add(methodBox);
        dialog.add(amountLabel);
        dialog.add(amountField);
        dialog.add(payButton);

        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
}
