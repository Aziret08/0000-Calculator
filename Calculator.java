package org.example.demo2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private String operator = "";
    private double num1 = 0;
    private boolean startNewNumber = true;

    public Calculator() {
        setTitle("Калькулятор");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Дисплей
        display = new JTextField("0");
        display.setFont(new Font("Helvetica Neue", Font.BOLD, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setPreferredSize(new Dimension(450, 100)); // Увеличиваем высоту дисплея
        add(display, BorderLayout.NORTH);

        // Панель кнопок
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
                "C", "⌫", "%", "÷",
                "7", "8", "9", "×",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "±", "0", ".", "="
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Helvetica Neue", Font.BOLD, 20));
            button.addActionListener(this);
            button.setFocusPainted(false);

            // Цветовая схема
            if (text.matches("[0-9.]")) {
                button.setBackground(new Color(245, 245, 245));
            } else if (text.equals("=")) {
                button.setBackground(new Color(76, 175, 80));
                button.setForeground(Color.WHITE);
            } else if (text.matches("[+\\-×÷%]")) {
                button.setBackground(new Color(255, 152, 0));
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(new Color(224, 224, 224));
            }

            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        try {
            if (command.matches("[0-9]")) {
                handleNumber(command);
            } else if (command.equals(".")) {
                handleDecimal();
            } else if (command.matches("[+\\-×÷%]")) {
                handleOperator(command);
            } else if (command.equals("=")) {
                calculate();
            } else if (command.equals("C")) {
                clear();
            } else if (command.equals("⌫")) {
                backspace();
            } else if (command.equals("±")) {
                toggleSign();
            }
        } catch (Exception ex) {
            display.setText("Ошибка");
            startNewNumber = true;
        }
    }

    private void handleNumber(String num) {
        if (startNewNumber) {
            display.setText(num);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + num);
        }
    }

    private void handleDecimal() {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    private void handleOperator(String op) {
        if (!operator.isEmpty() && !startNewNumber) {
            calculate();
        }
        num1 = Double.parseDouble(display.getText());
        operator = op;
        startNewNumber = true;
    }

    private void calculate() {
        if (operator.isEmpty()) return;

        double num2 = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "×":
                result = num1 * num2;
                break;
            case "÷":
                if (num2 == 0) {
                    display.setText("Ошибка");
                    operator = "";
                    startNewNumber = true;
                    return;
                }
                result = num1 / num2;
                break;
            case "%":
                result = num1 % num2;
                break;
        }

        display.setText(formatResult(result));
        operator = "";
        startNewNumber = true;
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            return String.format("%.8g", result);
        }
    }

    private void clear() {
        display.setText("0");
        operator = "";
        num1 = 0;
        startNewNumber = true;
    }

    private void backspace() {
        String text = display.getText();
        if (text.length() > 1) {
            display.setText(text.substring(0, text.length() - 1));
        } else {
            display.setText("0");
            startNewNumber = true;
        }
    }

    private void toggleSign() {
        double value = Double.parseDouble(display.getText());
        display.setText(formatResult(-value));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}
