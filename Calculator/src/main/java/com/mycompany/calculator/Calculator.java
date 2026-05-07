package com.mycompany.calculator;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Calculator extends JFrame implements ActionListener {

    private JButton btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn0,
            btnAdd, btnSubtract, btnMultiply, btnDivide, btnEqual, btnClear;
    private JTextField txtNumber;
    private double value;
    private String op;

    public Calculator() {

        setSize(350, 350);
        setTitle("Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

        txtNumber = new JTextField("0");
        txtNumber.setEditable(false);
        txtNumber.setHorizontalAlignment(JTextField.TRAILING);
        txtNumber.setFont(new Font("Digital", Font.BOLD, 15));

        // Number buttons
        btn1 = new JButton("1");
        btn1.setFont(new Font("Digital", Font.BOLD, 15));
        btn2 = new JButton("2");
        btn2.setFont(new Font("Digital", Font.BOLD, 15));
        btn3 = new JButton("3");
        btn3.setFont(new Font("Digital", Font.BOLD, 15));
        btn4 = new JButton("4");
        btn4.setFont(new Font("Digital", Font.BOLD, 15));
        btn5 = new JButton("5");
        btn5.setFont(new Font("Digital", Font.BOLD, 15));
        btn6 = new JButton("6");
        btn6.setFont(new Font("Digital", Font.BOLD, 15));
        btn7 = new JButton("7");
        btn7.setFont(new Font("Digital", Font.BOLD, 15));
        btn8 = new JButton("8");
        btn8.setFont(new Font("Digital", Font.BOLD, 15));
        btn9 = new JButton("9");
        btn9.setFont(new Font("Digital", Font.BOLD, 15));
        btn0 = new JButton("0");
        btn0.setFont(new Font("Digital", Font.BOLD, 15));

        // Buttons for operation
        btnDivide = new JButton("/");
        btnDivide.setFont(new Font("Digital", Font.BOLD, 15));
        btnDivide.setBackground(Color.decode("#FF0000"));
        btnDivide.setForeground(Color.WHITE);
        btnMultiply = new JButton("*");
        btnMultiply.setFont(new Font("Digital", Font.BOLD, 15));
        btnMultiply.setBackground(Color.decode("#FF0000"));
        btnMultiply.setForeground(Color.WHITE);
        btnSubtract = new JButton("-");
        btnSubtract.setFont(new Font("Digital", Font.BOLD, 15));
        btnSubtract.setBackground(Color.decode("#FF0000"));
        btnSubtract.setForeground(Color.WHITE);
        btnAdd = new JButton("+");
        btnAdd.setFont(new Font("Digital", Font.BOLD, 15));
        btnAdd.setBackground(Color.decode("#FF0000"));
        btnAdd.setForeground(Color.WHITE);
        btnEqual = new JButton("=");
        btnEqual.setFont(new Font("Digital", Font.BOLD, 15));
        btnEqual.setBackground(Color.decode("#FF0000"));
        btnEqual.setForeground(Color.WHITE);
        btnClear = new JButton("C");
        btnClear.setFont(new Font("Digital", Font.BOLD, 15));
        btnClear.setBackground(Color.decode("#FF0000"));
        btnClear.setForeground(Color.WHITE);

        gbc.gridwidth = 4;
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(txtNumber, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(btn7, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        add(btn8, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        add(btn9, gbc);

        gbc.gridx = 3;
        gbc.gridy = 1;
        add(btnDivide, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(btn4, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        add(btn5, gbc);

        gbc.gridx = 2;
        gbc.gridy = 2;
        add(btn6, gbc);

        gbc.gridx = 3;
        gbc.gridy = 2;
        add(btnMultiply, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(btn1, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        add(btn2, gbc);

        gbc.gridx = 2;
        gbc.gridy = 3;
        add(btn3, gbc);

        gbc.gridx = 3;
        gbc.gridy = 3;
        add(btnSubtract, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(btn0, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        add(btnClear, gbc);

        gbc.gridx = 2;
        gbc.gridy = 4;
        add(btnEqual, gbc);

        gbc.gridx = 3;
        gbc.gridy = 4;
        add(btnAdd, gbc);

        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);
        btn5.addActionListener(this);
        btn6.addActionListener(this);
        btn7.addActionListener(this);
        btn8.addActionListener(this);
        btn9.addActionListener(this);
        btn0.addActionListener(this);
        btnAdd.addActionListener(this);
        btnSubtract.addActionListener(this);
        btnMultiply.addActionListener(this);
        btnDivide.addActionListener(this);
        btnEqual.addActionListener(this);
        btnClear.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton btn = (JButton) e.getSource();
        double newValue = Double.parseDouble(txtNumber.getText());
        DecimalFormat decimalFormat = new DecimalFormat("0.###");
        
        if (txtNumber.getText().equalsIgnoreCase("0")) {
            txtNumber.setText(btn.getText());
        } else {
            txtNumber.setText(String.format("%s%s", txtNumber.getText(), btn.getText()));
        }

        switch (btn.getText()) {
            case "+":
            case "-":
            case "*":
            case "/":
                value = newValue;
                op = btn.getText();
                txtNumber.setText("0");
                break;
            case "=":
                switch (op) {
                    case "+": value += newValue;break;
                    case "-": value -= newValue;break;
                    case "*": value *= newValue;break;
                    case "/": value /= newValue;break;
                }
                txtNumber.setText(decimalFormat.format(value));
                break;
            case "C":
                value = 0;
                op = "";
                txtNumber.setText("0");
                break;
        }
    }
}
