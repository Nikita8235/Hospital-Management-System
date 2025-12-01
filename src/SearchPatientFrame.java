import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchPatientFrame extends JFrame {
    private JTextField tfId;

    public SearchPatientFrame() {
        setTitle("Search Patient");
        setSize(520, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0,102,204));
        add(panel);

        JLabel heading = new JLabel("Search Patient", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));
        panel.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2,2,10,10));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(30,60,30,60));
        center.add(label("Patient ID:"));
        tfId = new JTextField();
        center.add(tfId);
        panel.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        JButton btnSearch = createSmallButton("Search");
        JButton btnBack = createSmallButton("Back");
        bottom.add(btnSearch); bottom.add(btnBack);
        panel.add(bottom, BorderLayout.SOUTH);

        btnSearch.addActionListener(e -> searchPatient());
        btnBack.addActionListener(e -> dispose());
    }

    private JLabel label(String t) {
        JLabel l = new JLabel(t);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("Arial", Font.PLAIN, 15));
        return l;
    }

    private JButton createSmallButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(0,102,204));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(5,15,5,15));
        return btn;
    }

    private void searchPatient() {
        String idText = tfId.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Patient ID dalo!");
            return;
        }
        int pid;
        try {
            pid = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID number hona chahiye");
            return;
        }

        String sql = "SELECT p.patient_id, p.name, p.age, p.gender, p.phone, p.address, d.name AS doctor_name " +
                     "FROM patients p LEFT JOIN doctors d ON p.doctor_id=d.doctor_id WHERE p.patient_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pid);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String info = "ID: " + rs.getInt("patient_id") +
                                  "\nName: " + rs.getString("name") +
                                  "\nAge: " + rs.getInt("age") +
                                  "\nGender: " + rs.getString("gender") +
                                  "\nPhone: " + rs.getString("phone") +
                                  "\nAddress: " + rs.getString("address") +
                                  "\nDoctor: " + rs.getString("doctor_name");
                    JOptionPane.showMessageDialog(this, info);
                } else {
                    JOptionPane.showMessageDialog(this, "Patient not found.");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }
}