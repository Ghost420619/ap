package Packages;

import javax.swing.*;
import java.awt.*;

public class DetailsCourier extends Registration {

    private String selectedProduct;

    public String getSelectedProduct() {
        return selectedProduct;
    }
    public void details1() {
        // Modal dialog setup (blocks caller until closed)
        JDialog dialog = new JDialog((Frame) null, "Courier Details", true);
        dialog.setSize(400, 250);
        dialog.getContentPane().setBackground(Color.BLACK);
        dialog.setLayout(new BorderLayout());
        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 5, 5));
        panel.setBackground(Color.BLACK);
        //product selection
        JLabel labelProduct = new JLabel("Select the type of product you want to courier:");
        labelProduct.setForeground(Color.GREEN);
        labelProduct.setFont(new Font("Courier", Font.BOLD, 14));
        labelProduct.setHorizontalAlignment(SwingConstants.CENTER);
        //product choosing
        String[] products = {"Medicine", "Cosmetics", "Electronic Device", "Garments Product", "Furniture Product", "Book Materials", "Others"};
        JComboBox<String> productBox = new JComboBox<>(products);
        productBox.setBackground(Color.BLACK);
        productBox.setForeground(Color.GREEN);
        productBox.setFont(new Font("Courier", Font.PLAIN, 14));
        // Submit button
        JButton submitButton = new JButton("Submit");
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.GREEN);
        submitButton.setFocusPainted(false);
        submitButton.setFont(new Font("Courier", Font.BOLD, 14));

        submitButton.addActionListener(e -> {
            String productType = (String) productBox.getSelectedItem();

            // if selects "others"
            if (productType.equals("Others")) {
                // Show a small modal dialog to reliably collect custom product name
                JDialog inputDlg = new JDialog(dialog, "Custom Product", true);
                inputDlg.setSize(360, 140);
                inputDlg.setLayout(new GridLayout(3, 1, 5, 5));
                inputDlg.getContentPane().setBackground(Color.BLACK);

                JLabel prompt = new JLabel("Enter the name of the product:", SwingConstants.CENTER);
                prompt.setForeground(Color.GREEN);
                prompt.setFont(new Font("Courier", Font.BOLD, 13));

                JTextField customField = new JTextField();
                customField.setBackground(Color.BLACK);
                customField.setForeground(Color.GREEN);
                customField.setFont(new Font("Courier", Font.PLAIN, 14));

                JPanel btns = new JPanel(new FlowLayout());
                btns.setBackground(Color.BLACK);
                JButton ok = new JButton("OK");
                JButton cancel = new JButton("Cancel");
                ok.setBackground(Color.BLACK); ok.setForeground(Color.GREEN);
                cancel.setBackground(Color.BLACK); cancel.setForeground(Color.GREEN);
                btns.add(ok); btns.add(cancel);

                final String[] customResult = {null};

                ok.addActionListener(ev -> {
                    String txt = customField.getText();
                    if (txt == null || txt.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(inputDlg, "Product name cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    customResult[0] = txt.trim();
                    inputDlg.dispose();
                });

                cancel.addActionListener(ev -> {
                    customResult[0] = null;
                    inputDlg.dispose();
                });

                inputDlg.add(prompt);
                inputDlg.add(customField);
                inputDlg.add(btns);
                inputDlg.setLocationRelativeTo(dialog);
                inputDlg.setVisible(true);

                productType = customResult[0];

                // if user cancels or leaves empty
                if (productType == null || productType.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Product name cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

        //store
        selectedProduct = productType;

        JOptionPane.showMessageDialog(
            dialog,
            "You have selected: " + productType,
            "Confirmation",
            JOptionPane.INFORMATION_MESSAGE
        );

        dialog.dispose();
        });

        // Add components
        panel.add(labelProduct);
        panel.add(productBox);
        panel.add(submitButton);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
}
