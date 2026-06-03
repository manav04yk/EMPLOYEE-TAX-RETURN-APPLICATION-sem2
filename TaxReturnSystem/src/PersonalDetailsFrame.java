import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PersonalDetailsFrame extends JFrame {

    private JTextField nameField, addressField, contactField;
    private JRadioButton fullTimeBtn, partTimeBtn;
    private JButton nextBtn;

    public PersonalDetailsFrame() {

        setTitle("Personal Details");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Name
        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        // Address
        add(new JLabel("Address:"));
        addressField = new JTextField();
        add(addressField);

        // Contact
        add(new JLabel("Contact:"));
        contactField = new JTextField();
        add(contactField);

        // Employment
        add(new JLabel("Employment:"));
        JPanel panel = new JPanel();

        fullTimeBtn = new JRadioButton("Full-Time");
        partTimeBtn = new JRadioButton("Part-Time");

        ButtonGroup group = new ButtonGroup();
        group.add(fullTimeBtn);
        group.add(partTimeBtn);

        panel.add(fullTimeBtn);
        panel.add(partTimeBtn);

        add(panel);

        // Button
        nextBtn = new JButton("Next");
        add(new JLabel());
        add(nextBtn);

        // Event
        nextBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String address = addressField.getText();
                String contact = contactField.getText();
                String employment = "";

                if (fullTimeBtn.isSelected()) {
                    employment = "Full-Time";
                } else if (partTimeBtn.isSelected()) {
                    employment = "Part-Time";
                }

                //  Basic validation
                if (name.equals("") || address.equals("") || contact.equals("") || employment.equals("")) {
                    JOptionPane.showMessageDialog(null, "Fill all fields");
                }

                //  Contact length check
                else if (contact.length() != 8) {
                    JOptionPane.showMessageDialog(null, "Contact must be 8 digits");
                }

                // Contact number check
                else if (!contact.matches("[0-9]+")) {
                    JOptionPane.showMessageDialog(null, "Contact must contain numbers only");
                }

                else {
                    new TaxFrame(name, address, contact, employment);

                    //  visible
                    setVisible(false); // hide current frame
                }
            }
        });

        setVisible(true);
    }
}
