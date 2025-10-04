package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BillingSystem extends JFrame {
    private JTextArea billArea;
    private JButton generateButton;

    public BillingSystem() {
        setTitle("Restaurant Billing System");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        billArea = new JTextArea();
        generateButton = new JButton("Generate Bill");

        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                billArea.setText("Bill Generated...\n\n(This part should connect to backend methods)");
            }
        });

        add(new JScrollPane(billArea), BorderLayout.CENTER);
        add(generateButton, BorderLayout.SOUTH);
    }
}

