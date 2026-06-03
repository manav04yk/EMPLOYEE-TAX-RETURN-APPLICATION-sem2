import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TaxFrame extends JFrame {

    private JTextField incomeField, ex1Field, ex2Field;
    private JLabel resultLabel;
    private JButton calcBtn, saveBtn;

    private String name, address, contact, employment;
    private double tax = 0;

    public TaxFrame(String name, String address, String contact, String employment) {

        this.name = name;
        this.address = address;
        this.contact = contact;
        this.employment = employment;

        setTitle("Tax Details");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Fields
        add(new JLabel("Income:"));
        incomeField = new JTextField();
        add(incomeField);

        add(new JLabel("Exemption 1:"));
        ex1Field = new JTextField();
        add(ex1Field);

        add(new JLabel("Exemption 2:"));
        ex2Field = new JTextField();
        add(ex2Field);

        add(new JLabel("Tax:"));
        resultLabel = new JLabel("");
        add(resultLabel);

        //  Buttons
        calcBtn = new JButton("Calculate");
        saveBtn = new JButton("Save");

        add(calcBtn);
        add(saveBtn);

        //  CALCULATE BUTTON
        calcBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {
                    String incomeText = incomeField.getText();
                    String ex1Text = ex1Field.getText();
                    String ex2Text = ex2Field.getText();

                    // Empty validation
                    if (incomeText.equals("") || ex1Text.equals("") || ex2Text.equals("")) {
                        JOptionPane.showMessageDialog(null, "Fill all fields");
                    }

                    else {
                        double income = Double.parseDouble(incomeText);
                        double ex1 = Double.parseDouble(ex1Text);
                        double ex2 = Double.parseDouble(ex2Text);

                        //  Negative validation
                        if (income < 0 || ex1 < 0 || ex2 < 0) {
                            JOptionPane.showMessageDialog(null, "Values cannot be negative");

                            incomeField.setText("");
                            ex1Field.setText("");
                            ex2Field.setText("");
                        }

                        else {
                            // Tax calculation
                            tax = TaxCalculator.calculateTax(income, ex1, ex2);

                            resultLabel.setText(String.valueOf(tax));

                            JOptionPane.showMessageDialog(null, "Tax calculated");
                        }
                    }

                } catch (Exception ex) {
                    //  Exception handling
                    JOptionPane.showMessageDialog(null, "Enter valid numbers");
                }
            }
        });

        // SAVE BUTTON (FILE ek DATABASE)
        saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (resultLabel.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Calculate tax first");
                }

                else {
                    try {
                        double income = Double.parseDouble(incomeField.getText());
                        double ex1 = Double.parseDouble(ex1Field.getText());
                        double ex2 = Double.parseDouble(ex2Field.getText());

                        // SAVE TO FILE
                        FileHandler fh = new FileHandler();
                        fh.saveToFile(name, address, contact, employment, income, ex1, ex2, tax);

                        // SAVE sql
                        DatabaseManager db = new DatabaseManager();
                        db.connect();
                        db.insertRecord(name, address, contact, employment, income, ex1, ex2, tax);
                        db.close();

                        JOptionPane.showMessageDialog(null, "Saved to file and database!");

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error saving data");
                    }
                }
            }
        });

        setVisible(true);
    }
}