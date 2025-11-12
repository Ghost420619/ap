package Packages;

import javax.swing.*;
import java.awt.*;

/**
 * Combined workflow dialog: product selection then product-specific courier info
 * (amount/quantity/genre/weight). Results are stored into the provided
 * Information instance and total is calculated.
 */
public class CombinedWorkflow {
    private final Information information;

    public CombinedWorkflow(Information information) {
        this.information = information;
    }

    public void open() {
        JDialog dialog = new JDialog((Frame) null, "Courier - Product & Info", true);
        dialog.setSize(520, 420);
        dialog.getContentPane().setBackground(Color.BLACK);
        dialog.setLocationRelativeTo(null);

        CardLayout cards = new CardLayout();
        JPanel cardPanel = new JPanel(cards);
        cardPanel.setBackground(Color.BLACK);

        Font labelFont = new Font("Courier", Font.BOLD, 14);
        Font fieldFont = new Font("Courier", Font.PLAIN, 14);

        // --- Card 1: Product Selection ---
        JPanel productCard = new JPanel(new BorderLayout());
        productCard.setBackground(Color.BLACK);

        JLabel productLabel = new JLabel("Select product to courier:", SwingConstants.CENTER);
        productLabel.setForeground(Color.GREEN);
        productLabel.setFont(labelFont);
        productCard.add(productLabel, BorderLayout.NORTH);

        String[] products = {"Medicine", "Cosmetics", "Electronic Device", "Garments Product", "Furniture Product", "Book Materials", "Others"};
        JComboBox<String> productBox = new JComboBox<>(products);
        productBox.setBackground(Color.BLACK);
        productBox.setForeground(Color.GREEN);
        productBox.setFont(fieldFont);

        JPanel prodCenter = new JPanel(new FlowLayout());
        prodCenter.setBackground(Color.BLACK);
        prodCenter.add(productBox);
        productCard.add(prodCenter, BorderLayout.CENTER);

        JButton prodNext = new JButton("Next: Courier Info");
        prodNext.setBackground(Color.BLACK);
        prodNext.setForeground(Color.GREEN);
        prodNext.setFont(labelFont);
        prodNext.setFocusPainted(false);
        productCard.add(prodNext, BorderLayout.SOUTH);

        cardPanel.add(productCard, "product");

        // Wire next button to build and show the info card dynamically
        prodNext.addActionListener(e -> {
            String productType = (String) productBox.getSelectedItem();

            // If 'Others', ask for custom product name in a small modal
            if ("Others".equals(productType)) {
                JDialog inputDlg = new JDialog(dialog, "Custom Product", true);
                inputDlg.setSize(380, 140);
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
                cancel.addActionListener(ev -> { customResult[0] = null; inputDlg.dispose(); });

                inputDlg.add(prompt);
                inputDlg.add(customField);
                inputDlg.add(btns);
                inputDlg.setLocationRelativeTo(dialog);
                inputDlg.setVisible(true);

                productType = customResult[0];
                if (productType == null || productType.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Product name cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Build the info card dynamically
            JPanel infoCard = new JPanel();
            infoCard.setBackground(Color.BLACK);

            JLabel destLabel = new JLabel("Enter Destination Address:");
            destLabel.setForeground(Color.GREEN);
            destLabel.setFont(labelFont);
            JTextField destField = new JTextField();
            destField.setBackground(Color.BLACK);
            destField.setForeground(Color.GREEN);
            destField.setFont(fieldFont);

            JButton backBtn = new JButton("Back");
            backBtn.setBackground(Color.BLACK); backBtn.setForeground(Color.GREEN); backBtn.setFont(labelFont); backBtn.setFocusPainted(false);
            JButton submitBtn = new JButton("Submit");
            submitBtn.setBackground(Color.BLACK); submitBtn.setForeground(Color.GREEN); submitBtn.setFont(labelFont); submitBtn.setFocusPainted(false);

            // capture final selection for use inside listeners
            final String finalProduct = productType;

            // Medicine -> amount (count)
            if (productType.toLowerCase().contains("medicine")) {
                infoCard.setLayout(new GridLayout(5,1,8,8));
                JLabel amtLabel = new JLabel("Enter amount (number of units):"); amtLabel.setForeground(Color.GREEN); amtLabel.setFont(labelFont);
                JSpinner amtSpinner = new JSpinner(new SpinnerNumberModel(1,1,100,1));
                JComponent amtEditor = amtSpinner.getEditor();
                if (amtEditor instanceof JSpinner.DefaultEditor) {
                    JTextField spinnerText = ((JSpinner.DefaultEditor) amtEditor).getTextField();
                    spinnerText.setBackground(Color.BLACK); spinnerText.setForeground(Color.GREEN); spinnerText.setFont(fieldFont);
                }

                infoCard.add(destLabel); infoCard.add(destField);
                infoCard.add(amtLabel); infoCard.add(amtSpinner);
                JPanel btnPanel = new JPanel(new FlowLayout()); btnPanel.setBackground(Color.BLACK); btnPanel.add(backBtn); btnPanel.add(submitBtn); infoCard.add(btnPanel);

                submitBtn.addActionListener(ev -> {
                    String dest = destField.getText().trim();
                    int amt = (int) amtSpinner.getValue();
                    if (dest.isEmpty()) { JOptionPane.showMessageDialog(dialog, "❌ Please enter a valid destination!", "Error", JOptionPane.ERROR_MESSAGE); return; }
                    information.setProductName(finalProduct);
                    information.a = dest;
                    information.quantity = amt;
                    information.calculateTotal();
                    JOptionPane.showMessageDialog(dialog, "✅ Information Submitted!\n\nProduct: " + finalProduct + "\nDestination: " + dest + "\nAmount: " + amt + "\nTotal Bill: " + information.T + " TK", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                });

                backBtn.addActionListener(ev -> cards.show(cardPanel, "product"));

            // Electronics -> device chooser + quantity 1..5
            } else if (productType.toLowerCase().contains("electronic")) {
                infoCard.setLayout(new GridLayout(6,1,8,8));
                JLabel deviceLabel = new JLabel("Select Electronic Device:"); deviceLabel.setForeground(Color.GREEN); deviceLabel.setFont(labelFont);
                String[] devices = {"Laptop", "Mobile Phone", "Tablet", "Camera", "Headphones"};
                JComboBox<String> deviceBox = new JComboBox<>(devices); deviceBox.setBackground(Color.BLACK); deviceBox.setForeground(Color.GREEN); deviceBox.setFont(fieldFont);
                JLabel qLabel = new JLabel("Select quantity (1-5):"); qLabel.setForeground(Color.GREEN); qLabel.setFont(labelFont);
                JSpinner qtySpinner = new JSpinner(new SpinnerNumberModel(1,1,5,1)); JComponent qtyEditor = qtySpinner.getEditor(); if (qtyEditor instanceof JSpinner.DefaultEditor) { JTextField st = ((JSpinner.DefaultEditor) qtyEditor).getTextField(); st.setBackground(Color.BLACK); st.setForeground(Color.GREEN); st.setFont(fieldFont); }

                infoCard.add(destLabel); infoCard.add(destField);
                infoCard.add(deviceLabel); infoCard.add(deviceBox);
                infoCard.add(qLabel); infoCard.add(qtySpinner);
                JPanel btnPanel2 = new JPanel(new FlowLayout()); btnPanel2.setBackground(Color.BLACK); btnPanel2.add(backBtn); btnPanel2.add(submitBtn); infoCard.add(btnPanel2);

                submitBtn.addActionListener(ev -> {
                    String dest = destField.getText().trim();
                    int qty = (int) qtySpinner.getValue();
                    String device = (String) deviceBox.getSelectedItem();
                    if (dest.isEmpty()) { JOptionPane.showMessageDialog(dialog, "❌ Please enter a valid destination!", "Error", JOptionPane.ERROR_MESSAGE); return; }
                    information.setProductName("Electronic - " + device);
                    information.a = dest;
                    information.quantity = qty;
                    information.calculateTotal();
                    JOptionPane.showMessageDialog(dialog, "✅ Information Submitted!\n\nProduct: " + device + "\nDestination: " + dest + "\nQuantity: " + qty + "\nTotal Bill: " + information.T + " TK", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                });

                backBtn.addActionListener(ev -> cards.show(cardPanel, "product"));

            // Books -> genre + quantity
            } else if (productType.toLowerCase().contains("book")) {
                infoCard.setLayout(new GridLayout(7,1,8,8));
                JLabel genreLabel = new JLabel("Select Book Genre:"); genreLabel.setForeground(Color.GREEN); genreLabel.setFont(labelFont);
                String[] genres = {"Fiction", "Non-Fiction", "Academic", "Comics", "Other"};
                JComboBox<String> genreBox = new JComboBox<>(genres); genreBox.setBackground(Color.BLACK); genreBox.setForeground(Color.GREEN); genreBox.setFont(fieldFont);
                JLabel bookQtyLabel = new JLabel("Select quantity:"); bookQtyLabel.setForeground(Color.GREEN); bookQtyLabel.setFont(labelFont);
                JSpinner bookQtySpinner = new JSpinner(new SpinnerNumberModel(1,1,20,1)); JComponent bookQtyEditor = bookQtySpinner.getEditor(); if (bookQtyEditor instanceof JSpinner.DefaultEditor) { JTextField st = ((JSpinner.DefaultEditor) bookQtyEditor).getTextField(); st.setBackground(Color.BLACK); st.setForeground(Color.GREEN); st.setFont(fieldFont); }

                infoCard.add(destLabel); infoCard.add(destField);
                infoCard.add(genreLabel); infoCard.add(genreBox);
                infoCard.add(bookQtyLabel); infoCard.add(bookQtySpinner);
                JPanel btnPanel3 = new JPanel(new FlowLayout()); btnPanel3.setBackground(Color.BLACK); btnPanel3.add(backBtn); btnPanel3.add(submitBtn); infoCard.add(btnPanel3);

                submitBtn.addActionListener(ev -> {
                    String dest = destField.getText().trim();
                    int qty = (int) bookQtySpinner.getValue();
                    String genre = (String) genreBox.getSelectedItem();
                    if (dest.isEmpty()) { JOptionPane.showMessageDialog(dialog, "❌ Please enter a valid destination!", "Error", JOptionPane.ERROR_MESSAGE); return; }
                    information.setProductName(finalProduct);
                    information.a = dest;
                    information.quantity = qty;
                    information.bookGenre = genre;
                    information.calculateTotal();
                    JOptionPane.showMessageDialog(dialog, "✅ Information Submitted!\n\nProduct: " + finalProduct + "\nGenre: " + genre + "\nDestination: " + dest + "\nQuantity: " + qty + "\nTotal Bill: " + information.T + " TK", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                });

                backBtn.addActionListener(ev -> cards.show(cardPanel, "product"));

            // Cosmetics -> item picker + quantity
            } else if (productType.toLowerCase().contains("cosmetic")) {
                infoCard.setLayout(new GridLayout(6,1,8,8));
                JLabel cosLabel = new JLabel("Select Cosmetic Item:"); cosLabel.setForeground(Color.GREEN); cosLabel.setFont(labelFont);
                String[] cosmetics = {"Foundation", "Lipstick", "Mascara", "Eyeliner", "Blush"};
                JComboBox<String> cosBox = new JComboBox<>(cosmetics); cosBox.setBackground(Color.BLACK); cosBox.setForeground(Color.GREEN); cosBox.setFont(fieldFont);
                JLabel cosQtyLabel = new JLabel("Select quantity:"); cosQtyLabel.setForeground(Color.GREEN); cosQtyLabel.setFont(labelFont);
                JSpinner cosQtySpinner = new JSpinner(new SpinnerNumberModel(1,1,10,1)); JComponent cosQtyEditor = cosQtySpinner.getEditor(); if (cosQtyEditor instanceof JSpinner.DefaultEditor) { JTextField st = ((JSpinner.DefaultEditor) cosQtyEditor).getTextField(); st.setBackground(Color.BLACK); st.setForeground(Color.GREEN); st.setFont(fieldFont); }

                infoCard.add(destLabel); infoCard.add(destField);
                infoCard.add(cosLabel); infoCard.add(cosBox);
                infoCard.add(cosQtyLabel); infoCard.add(cosQtySpinner);
                JPanel btnPanel4 = new JPanel(new FlowLayout()); btnPanel4.setBackground(Color.BLACK); btnPanel4.add(backBtn); btnPanel4.add(submitBtn); infoCard.add(btnPanel4);

                submitBtn.addActionListener(ev -> {
                    String dest = destField.getText().trim();
                    int qty = (int) cosQtySpinner.getValue();
                    String item = (String) cosBox.getSelectedItem();
                    if (dest.isEmpty()) { JOptionPane.showMessageDialog(dialog, "❌ Please enter a valid destination!", "Error", JOptionPane.ERROR_MESSAGE); return; }
                    information.setProductName("Cosmetics - " + item);
                    information.a = dest;
                    information.quantity = qty;
                    information.calculateTotal();
                    JOptionPane.showMessageDialog(dialog, "✅ Information Submitted!\n\nProduct: " + item + "\nDestination: " + dest + "\nQuantity: " + qty + "\nTotal Bill: " + information.T + " TK", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                });

                backBtn.addActionListener(ev -> cards.show(cardPanel, "product"));

            // Garments -> item picker + quantity
            } else if (productType.toLowerCase().contains("garment")) {
                infoCard.setLayout(new GridLayout(6,1,8,8));
                JLabel garLabel = new JLabel("Select Garment Item:"); garLabel.setForeground(Color.GREEN); garLabel.setFont(labelFont);
                String[] garments = {"Shirt", "Jeans", "Trousers", "Jacket", "Hoodie", "Shorts", "Sweater"};
                JComboBox<String> garBox = new JComboBox<>(garments); garBox.setBackground(Color.BLACK); garBox.setForeground(Color.GREEN); garBox.setFont(fieldFont);
                JLabel garQtyLabel = new JLabel("Select quantity:"); garQtyLabel.setForeground(Color.GREEN); garQtyLabel.setFont(labelFont);
                JSpinner garQtySpinner = new JSpinner(new SpinnerNumberModel(1,1,10,1)); JComponent garQtyEditor = garQtySpinner.getEditor(); if (garQtyEditor instanceof JSpinner.DefaultEditor) { JTextField st = ((JSpinner.DefaultEditor) garQtyEditor).getTextField(); st.setBackground(Color.BLACK); st.setForeground(Color.GREEN); st.setFont(fieldFont); }

                infoCard.add(destLabel); infoCard.add(destField);
                infoCard.add(garLabel); infoCard.add(garBox);
                infoCard.add(garQtyLabel); infoCard.add(garQtySpinner);
                JPanel btnPanel5 = new JPanel(new FlowLayout()); btnPanel5.setBackground(Color.BLACK); btnPanel5.add(backBtn); btnPanel5.add(submitBtn); infoCard.add(btnPanel5);

                submitBtn.addActionListener(ev -> {
                    String dest = destField.getText().trim();
                    int qty = (int) garQtySpinner.getValue();
                    String item = (String) garBox.getSelectedItem();
                    if (dest.isEmpty()) { JOptionPane.showMessageDialog(dialog, "❌ Please enter a valid destination!", "Error", JOptionPane.ERROR_MESSAGE); return; }
                    information.setProductName("Garments - " + item);
                    information.a = dest;
                    information.quantity = qty;
                    information.calculateTotal();
                    JOptionPane.showMessageDialog(dialog, "✅ Information Submitted!\n\nProduct: " + item + "\nDestination: " + dest + "\nQuantity: " + qty + "\nTotal Bill: " + information.T + " TK", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                });

                backBtn.addActionListener(ev -> cards.show(cardPanel, "product"));

            // Furniture -> item picker + small quantity
            } else if (productType.toLowerCase().contains("furniture")) {
                infoCard.setLayout(new GridLayout(6,1,8,8));
                JLabel furnLabel = new JLabel("Select Furniture Item:"); furnLabel.setForeground(Color.GREEN); furnLabel.setFont(labelFont);
                String[] furns = {"Bed", "Chair", "Table", "Sofa", "Bookshelf", "Dressing Table", "Dining Set"};
                JComboBox<String> furnBox = new JComboBox<>(furns); furnBox.setBackground(Color.BLACK); furnBox.setForeground(Color.GREEN); furnBox.setFont(fieldFont);
                JLabel furnQtyLabel = new JLabel("Select quantity:"); furnQtyLabel.setForeground(Color.GREEN); furnQtyLabel.setFont(labelFont);
                JSpinner furnQtySpinner = new JSpinner(new SpinnerNumberModel(1,1,5,1)); JComponent furnQtyEditor = furnQtySpinner.getEditor(); if (furnQtyEditor instanceof JSpinner.DefaultEditor) { JTextField st = ((JSpinner.DefaultEditor) furnQtyEditor).getTextField(); st.setBackground(Color.BLACK); st.setForeground(Color.GREEN); st.setFont(fieldFont); }

                infoCard.add(destLabel); infoCard.add(destField);
                infoCard.add(furnLabel); infoCard.add(furnBox);
                infoCard.add(furnQtyLabel); infoCard.add(furnQtySpinner);
                JPanel btnPanel6 = new JPanel(new FlowLayout()); btnPanel6.setBackground(Color.BLACK); btnPanel6.add(backBtn); btnPanel6.add(submitBtn); infoCard.add(btnPanel6);

                submitBtn.addActionListener(ev -> {
                    String dest = destField.getText().trim();
                    int qty = (int) furnQtySpinner.getValue();
                    String item = (String) furnBox.getSelectedItem();
                    if (dest.isEmpty()) { JOptionPane.showMessageDialog(dialog, "❌ Please enter a valid destination!", "Error", JOptionPane.ERROR_MESSAGE); return; }
                    information.setProductName("Furniture - " + item);
                    information.a = dest;
                    information.quantity = qty;
                    information.calculateTotal();
                    JOptionPane.showMessageDialog(dialog, "✅ Information Submitted!\n\nProduct: " + item + "\nDestination: " + dest + "\nQuantity: " + qty + "\nTotal Bill: " + information.T + " TK", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                });

                backBtn.addActionListener(ev -> cards.show(cardPanel, "product"));

            // Default -> weight based
            } else {
                infoCard.setLayout(new GridLayout(5,1,8,8));
                JLabel weightLabel = new JLabel("Enter Product Weight (KG):"); weightLabel.setForeground(Color.GREEN); weightLabel.setFont(labelFont);
                JSpinner weightSpinner = new JSpinner(new SpinnerNumberModel(1,1,500,1));
                JComponent wEditor = weightSpinner.getEditor(); if (wEditor instanceof JSpinner.DefaultEditor) { JTextField spinnerText = ((JSpinner.DefaultEditor) wEditor).getTextField(); spinnerText.setBackground(Color.BLACK); spinnerText.setForeground(Color.GREEN); spinnerText.setFont(fieldFont); }

                infoCard.add(destLabel); infoCard.add(destField);
                infoCard.add(weightLabel); infoCard.add(weightSpinner);
                JPanel btnPanel7 = new JPanel(new FlowLayout()); btnPanel7.setBackground(Color.BLACK); btnPanel7.add(backBtn); btnPanel7.add(submitBtn); infoCard.add(btnPanel7);

                submitBtn.addActionListener(ev -> {
                    String dest = destField.getText().trim();
                    int weight = (int) weightSpinner.getValue();
                    if (dest.isEmpty()) { JOptionPane.showMessageDialog(dialog, "❌ Please enter a valid destination!", "Error", JOptionPane.ERROR_MESSAGE); return; }
                    information.setProductName(finalProduct);
                    information.a = dest;
                    information.b = weight;
                    information.calculateTotal();
                    JOptionPane.showMessageDialog(dialog, "✅ Information Submitted!\n\nProduct: " + finalProduct + "\nDestination: " + dest + "\nWeight: " + weight + " KG\nTotal Bill: " + information.T + " TK", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                });

                backBtn.addActionListener(ev -> cards.show(cardPanel, "product"));
            }

            cardPanel.add(infoCard, "info");
            cards.show(cardPanel, "info");
        });

        dialog.add(cardPanel);
        dialog.setVisible(true);
    }
}
