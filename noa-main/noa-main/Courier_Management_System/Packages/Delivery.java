package Packages;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.ThreadLocalRandom;

public class Delivery extends DetailsCourier {

    /**
     * Show delivery information and offer a Feedback button that opens the
     * feedback dialog (passes registration/info/payment objects).
     */
    public void details2(Registration reg, Information info, Payment payment) {
        // Randomly select a delivery day in the range 1..7
        int days = ThreadLocalRandom.current().nextInt(1, 8); // upper bound exclusive

        // Modal dialog (blocks caller until closed)
        JDialog dialog = new JDialog((Frame) null, "Delivery Information", true);
        dialog.setSize(420, 220);
        dialog.getContentPane().setBackground(Color.BLACK);
        dialog.setLayout(new BorderLayout(10,10));

        // Message label
        JLabel label = new JLabel("Your product will reach the destination in " + days + " day" + (days > 1 ? "s." : "."));
        label.setFont(new Font("Courier", Font.PLAIN, 14));
        label.setForeground(Color.GREEN);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(20,10,10,10));

        dialog.add(label, BorderLayout.CENTER);

        // Buttons panel: Close and Feedback
        JPanel btns = new JPanel(new FlowLayout());
        btns.setBackground(Color.BLACK);
        JButton closeBtn = new JButton("Close");
        closeBtn.setBackground(Color.BLACK); closeBtn.setForeground(Color.GREEN);
        JButton feedbackBtn = new JButton("Feedback");
        feedbackBtn.setBackground(Color.BLACK); feedbackBtn.setForeground(Color.GREEN);
        btns.add(feedbackBtn);
        btns.add(closeBtn);
        dialog.add(btns, BorderLayout.SOUTH);

        // Feedback action: open feedback dialog (requires reg/info/payment)
        feedbackBtn.addActionListener(e -> {
            if (reg == null || info == null || payment == null) {
                JOptionPane.showMessageDialog(dialog, "❌ Missing information to provide feedback.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Feedback fb = new Feedback(reg, info, payment);
            fb.FB(); // opens modal feedback dialog
            // after feedback, close the delivery dialog
            dialog.dispose();
        });

        closeBtn.addActionListener(e -> dialog.dispose());

        // show dialog
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
}
