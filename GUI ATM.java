import javax.swing.*;
import java.awt.event.*;

public class ATMGUI {

    static int balance = 1000;

    public static void main(String[] args) {

        JFrame f = new JFrame("ATM");

        JLabel l = new JLabel("Enter Amount:");
        l.setBounds(50, 50, 150, 30);

        JTextField t = new JTextField();
        t.setBounds(150, 50, 150, 30);

        JButton b1 = new JButton("Check Balance");
        b1.setBounds(50, 100, 150, 30);

        JButton b2 = new JButton("Deposit");
        b2.setBounds(50, 150, 150, 30);

        JButton b3 = new JButton("Withdraw");
        b3.setBounds(50, 200, 150, 30);

        JLabel result = new JLabel("");
        result.setBounds(50, 250, 300, 30);

        // Check Balance
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                result.setText("Balance: " + balance);
            }
        });

        // Deposit
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int amt = Integer.parseInt(t.getText());
                balance = balance + amt;
                result.setText("Deposited");
            }
        });

        // Withdraw
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int amt = Integer.parseInt(t.getText());

                if (amt <= balance) {
                    balance = balance - amt;
                    result.setText("Withdrawn");
                } else {
                    result.setText("Not enough balance");
                }
            }
        });

        f.add(l);
        f.add(t);
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(result);

        f.setSize(400, 350);
        f.setLayout(null);
        f.setVisible(true);
    }
}