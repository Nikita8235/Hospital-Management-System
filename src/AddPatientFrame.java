import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class AddPatientFrame extends JFrame {

    private JTextField tfPatientId;
    private JTextField tfDoctorId;
    private JTextField tfName;
    private JTextField tfAge;
    private JComboBox<String> cbGender;
    private JTextField tfPhone;
    private JTextField tfAddress;
    private JButton btnAddPatient;

    public AddPatientFrame() {
        setTitle("Patient Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null); // center on screen

        initComponents();
    }

    private void initComponents() {
        // main panel
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // labels and fields
        JLabel lblPatientId = new JLabel("Patient ID:");
        tfPatientId = new JTextField(15);

        JLabel lblDoctorId = new JLabel("Doctor ID:");
        tfDoctorId = new JTextField(15);

        JLabel lblName = new JLabel("Name:");
        tfName = new JTextField(15);

        JLabel lblAge = new JLabel("Age:");
        tfAge = new JTextField(15);

        JLabel lblGender = new JLabel("Gender:");
        cbGender = new JComboBox<>(new String[] { "Male", "Female", "Other" });

        JLabel lblPhone = new JLabel("Phone:");
        tfPhone = new JTextField(15);

        JLabel lblAddress = new JLabel("Address:");
        tfAddress = new JTextField(15);

        btnAddPatient = new JButton("Add Patient");

        // Row 0 - Patient ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(lblPatientId, gbc);
        gbc.gridx = 1;
        panel.add(tfPatientId, gbc);

        // Row 1 - Doctor ID
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblDoctorId, gbc);
        gbc.gridx = 1;
        panel.add(tfDoctorId, gbc);

        // Row 2 - Name
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblName, gbc);
        gbc.gridx = 1;
        panel.add(tfName, gbc);

        // Row 3 - Age
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(lblAge, gbc);
        gbc.gridx = 1;
        panel.add(tfAge, gbc);

        // Row 4 - Gender
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(lblGender, gbc);
        gbc.gridx = 1;
        panel.add(cbGender, gbc);

        // Row 5 - Phone
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(lblPhone, gbc);
        gbc.gridx = 1;
        panel.add(tfPhone, gbc);

        // Row 6 - Address
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(lblAddress, gbc);
        gbc.gridx = 1;
        panel.add(tfAddress, gbc);

        // Row 7 - Button
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnAddPatient, gbc);

        add(panel);

        // button action
        btnAddPatient.addActionListener(this::onAddPatientClicked);
    }

    private void onAddPatientClicked(ActionEvent e) {
        addPatient();
    }

    private void addPatient() {
        // UI se values le lo
        String pidText = tfPatientId.getText().trim();
        String didText = tfDoctorId.getText().trim();
        String name = tfName.getText().trim();
        String ageText = tfAge.getText().trim();
        String gender = cbGender.getSelectedItem().toString();
        String phone = tfPhone.getText().trim();
        String address = tfAddress.getText().trim();

        // Basic validation
        if (pidText.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Patient ID aur Name mandatory hain.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "INSERT INTO patients " +
                "(patient_id, doctor_id, name, age, gender, phone, address) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // patient_id (required)
            pst.setInt(1, Integer.parseInt(pidText));

            // doctor_id (NULL allow hai) → agar khali hai to NULL bhejo
            if (didText.isEmpty()) {
                pst.setNull(2, java.sql.Types.INTEGER);
            } else {
                pst.setInt(2, Integer.parseInt(didText));
            }

            // name (required)
            pst.setString(3, name);

            // age (NULL allow hai)
            if (ageText.isEmpty()) {
                pst.setNull(4, java.sql.Types.INTEGER);
            } else {
                pst.setInt(4, Integer.parseInt(ageText));
            }

            // gender
            pst.setString(5, gender);

            // phone
            pst.setString(6, phone);

            // address
            pst.setString(7, address);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this,
                        "Patient added successfully!");
                clearPatientForm();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to add patient.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values for Patient ID, Doctor ID, and Age.",
                    "Number Format Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this,
                    "Patient ID already exists. Please use a different ID.",
                    "Duplicate Key",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Database error: " + ex.getMessage(),
                    "SQL Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearPatientForm() {
        tfPatientId.setText("");
        tfDoctorId.setText("");
        tfName.setText("");
        tfAge.setText("");
        tfPhone.setText("");
        tfAddress.setText("");
        cbGender.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        // optional: system look and feel
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new AddPatientFrame().setVisible(true);
        });
    }
}