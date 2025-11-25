package client;

import javax.swing.*;
import java.awt.event.*;
import java.rmi.Naming;
import shared.Addition;

public class AdditionClient {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Addition via RMI");
        JLabel l1 = new JLabel("Number 1:");
        JLabel l2 = new JLabel("Number 2:");
        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JButton btn = new JButton("Add");
        JLabel res = new JLabel("Result:");

        l1.setBounds(20, 20, 80, 30); t1.setBounds(120, 20, 100, 30);
        l2.setBounds(20, 60, 80, 30); t2.setBounds(120, 60, 100, 30);
        btn.setBounds(20, 100, 80, 30); res.setBounds(120, 100, 200, 30);

        frame.add(l1); frame.add(t1); frame.add(l2); frame.add(t2);
        frame.add(btn); frame.add(res);

        frame.setSize(350, 200); frame.setLayout(null);
        frame.setVisible(true); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Addition add = (Addition) Naming.lookup("rmi://localhost:1099/AddService");
                    int num1 = Integer.parseInt(t1.getText());
                    int num2 = Integer.parseInt(t2.getText());
                    int sum = add.add(num1, num2);
                    res.setText("Result: " + sum);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
}

