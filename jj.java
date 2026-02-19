package miniproject;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class jj extends JFrame {

    private JPanel contentPane;
    private JTextField textField;
    
    double firstNum = 0;
    double secondNum = 0;
    double result = 0;
    String operations = "";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                jj frame = new jj();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public jj() {
        setTitle("Smart Dropdown Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 600); 
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(15, 15));

        textField = new JTextField();
        textField.setFont(new Font("Tahoma", Font.BOLD, 26));
        textField.setHorizontalAlignment(SwingConstants.RIGHT);     
        textField.setEditable(false);
        textField.setBackground(Color.WHITE);
        contentPane.add(textField, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(6, 4, 10, 10)); 
        contentPane.add(buttonPanel, BorderLayout.CENTER);

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+",
            "BMI", "Currency", "Unit", "."
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Tahoma", Font.BOLD, 15));
            
            if(text.equals("BMI")) btn.setBackground(new Color(255, 165, 0));
            else if(text.equals("Currency")) btn.setBackground(new Color(0, 191, 255));
            else if(text.equals("Unit")) btn.setBackground(new Color(238, 130, 238));
            else if(text.equals("=")) btn.setBackground(new Color(144, 238, 144));
            else if(text.equals("C")) btn.setBackground(new Color(255, 99, 71));
            
            buttonPanel.add(btn);

            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String cmd = e.getActionCommand();

                    try {
                        
                        if (cmd.equals("Unit")) {
                            if (!textField.getText().isEmpty()) {
                                double val = Double.parseDouble(textField.getText());
                                String[] units = {"Meter to Feet", "Feet to Meter", "KM to Meter", "Meter to KM"};
                                String choice = (String) JOptionPane.showInputDialog(null, "Choose Conversion:", 
                                        "Unit Converter", 3, null, units, units);
                                
                                if(choice != null) {
                                    if(choice.equals("Meter to Feet")) textField.setText(String.format("%.2f ft", val * 3.28));
                                    else if(choice.equals("Feet to Meter")) textField.setText(String.format("%.2f m", val / 3.28));
                                    else if(choice.equals("KM to Meter")) textField.setText(String.format("%.0f m", val * 1000));
                                    else if(choice.equals("Meter to KM")) textField.setText(String.format("%.3f km", val / 1000));
                                }
                            }
                        }

                        
                        else if (cmd.equals("Currency")) {
                            if (!textField.getText().isEmpty()) {
                                double val = Double.parseDouble(textField.getText());
                                String[] curr = {"INR to USD ($)", "USD to INR (₹)", "INR to EUR (€)"};
                                String choice = (String) JOptionPane.showInputDialog(null, "Select Currency:", 
                                        "Converter", 3, null, curr, curr);
                                
                                if(choice != null) {
                                    if(choice.contains("USD ($)")) textField.setText(String.format("$ %.2f", val / 83.0));
                                    else if(choice.contains("INR (₹)")) textField.setText(String.format("₹ %.2f", val * 83.0));
                                    else if(choice.contains("EUR (€)")) textField.setText(String.format("€ %.2f", val / 90.0));
                                    
                                }
                            }
                        }

                       
                        else if (cmd.equals("BMI")) {
                            if (!textField.getText().isEmpty()) {
                                double height = Double.parseDouble(textField.getText());
                                String wStr = JOptionPane.showInputDialog("Enter Weight in KG:");
                                if (wStr != null) {
                                    double weight = Double.parseDouble(wStr);
                                    double bmi = weight / (height * height);
                                    String status = (bmi < 18.5) ? "Under" : (bmi < 25) ? "Normal" : "Over";
                                    textField.setText(String.format("BMI: %.1f (%s)", bmi, status));
                                }
                            }
                        }

                        
                        else if (Character.isDigit(cmd.charAt(0)) || cmd.equals(".")) {
                            textField.setText(textField.getText() + cmd);
                        }
                        else if (cmd.equals("C")) {
                            textField.setText(""); firstNum = 0; operations = "";
                        }
                        else if (cmd.equals("=")) {
                            secondNum = Double.parseDouble(textField.getText());
                            if (operations.equals("+")) result = firstNum + secondNum;
                            else if (operations.equals("-")) result = firstNum - secondNum;
                            else if (operations.equals("*")) result = firstNum * secondNum;
                            else if (operations.equals("/")) result = firstNum / secondNum;
                            textField.setText(String.valueOf(result));
                            operations = ""; 
                        }
                        else {
                            firstNum = Double.parseDouble(textField.getText());
                            operations = cmd; textField.setText("");
                        }
                    } catch (Exception ex) { textField.setText("Error"); }
                }
            });
            }
        
    }
}



