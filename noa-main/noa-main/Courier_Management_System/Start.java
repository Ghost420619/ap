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

    // buttons (only Log In and Register kept in main window)
    JPanel panel = new JPanel();
    panel.setLayout(new GridLayout(2, 1, 10, 10));
    panel.setBackground(Color.BLACK);

    // label
    JLabel welcome = new JLabel("<html><center>-----------------------------------------------------------------------------------------<br>WELCOME TO MR WORLD WIDE COURIER SERVICE<br>-----------------------------------------------------------------------------------------</center></html>");
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        welcome.setForeground(Color.GREEN);
        welcome.setFont(new Font("Courier", Font.BOLD, 16));
        welcome.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));

        // Buttons (only two visible in the main window)
        JButton loginBtn = new JButton("Log In");
        JButton registerBtn = new JButton("Register Customer");
        JButton[] buttons = {loginBtn, registerBtn};

        for (JButton btn : buttons) {
            btn.setBackground(Color.BLACK);
            btn.setForeground(Color.GREEN);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Courier", Font.BOLD, 14));
            panel.add(btn);
        }

    // create objects for each class
    Registration r = new Registration();
    // DetailsCourier not used directly anymore; CombinedWorkflow handles product + info
    Delivery d = new Delivery();
    Information c = new Information();
    Payment z = new Payment(c);

    CombinedWorkflow cw = new CombinedWorkflow(c);

        // button actions
        loginBtn.addActionListener(e -> {
            // open login window (will set data on successful login)
            boolean ok = r.LogIn();
            if (ok) {
                // proceed through the same workflow as registration
                cw.open();
                z.PM();
                d.details2(r, c, z);
            }
        });

        registerBtn.addActionListener(e -> {
            // 1) Register (modal dialog)
            r.SignUp(); // blocks until done

            // 2) Open combined product+info dialog (single window)
            cw.open(); // fills data into `c`

            // 3) Payment (modal)
            z.PM();

            // 4) Delivery info (modal) - includes a Feedback button
            d.details2(r, c, z);
        });

        // add components to frame
        frame.add(welcome, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        frame.getContentPane().setBackground(Color.BLACK);
        frame.setVisible(true);
    }
}
