import Packages.*;
import javax.swing.*;
import java.awt.*;

public class Start {

    public static void main(String[] args) {
        // main Frame
        JFrame frame = new JFrame("MR World Wide Courier Service");
        frame.setSize(500, 550); // extra space for login button
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 1, 10, 10)); // 8 buttons
        panel.setBackground(Color.BLACK);

        //label
        JLabel welcome = new JLabel("<html><center>-----------------------------------------------------------------------------------------<br>WELCOME TO MR WORLD WIDE COURIER SERVICE<br>-----------------------------------------------------------------------------------------</center></html>");
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        welcome.setForeground(Color.GREEN);
        welcome.setFont(new Font("Courier", Font.BOLD, 16));
        welcome.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));

        // Buttons
        JButton loginBtn = new JButton("1. Log In");
        JButton registerBtn = new JButton("2. Register Customer");
        JButton productBtn = new JButton("3. Select Product");
        JButton courierInfoBtn = new JButton("4. Enter Courier Info");
        JButton customerDetailsBtn = new JButton("5. Show Customer Details");
        JButton deliveryBtn = new JButton("6. Delivery Info");
        JButton paymentBtn = new JButton("7. Payment");
        JButton feedbackBtn = new JButton("8. Feedback");
        // store button in array
        JButton[] buttons = {loginBtn, registerBtn, productBtn, courierInfoBtn, customerDetailsBtn, deliveryBtn, paymentBtn, feedbackBtn};


        for (JButton btn : buttons) {
            btn.setBackground(Color.BLACK);
            btn.setForeground(Color.GREEN);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Courier", Font.BOLD, 14));
        }

        // add buttons to panel
        for (JButton btn : buttons) {
            panel.add(btn);
        }

        // create objects for each class
        Registration r = new Registration();
        DetailsCourier x = new DetailsCourier();
        Delivery d = new Delivery();
        Information c = new Information();
        Payment z = new Payment(c);

        // button actions
        loginBtn.addActionListener(e -> r.LogIn());
        registerBtn.addActionListener(e -> r.SignUp());
        productBtn.addActionListener(e -> x.details1());
        deliveryBtn.addActionListener(e -> d.details2());
        customerDetailsBtn.addActionListener(e -> r.showCusDetails());

        courierInfoBtn.addActionListener(e -> {
            // set product name from detailscourier before sending info
            c.setProductName(x.getSelectedProduct());
            c.sendInfo();
        });

        paymentBtn.addActionListener(e -> z.PM());

        feedbackBtn.addActionListener(e -> {
            Feedback dp = new Feedback(r, c, z);
            dp.FB();
        });

        // add components to frame
        frame.add(welcome, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        frame.getContentPane().setBackground(Color.BLACK);
        frame.setVisible(true);
    }
}
