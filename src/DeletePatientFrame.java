import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeletePatientFrame extends JFrame {
    private JTextField tfId;

    public DeletePatientFrame() {
        setTitle("Delete Patient");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(0,102,204));
        add(p);

        JLabel heading = new JLabel("Delete Patient", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));
        p.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2,2,10,10));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(30,60,30,60));
        center.add(label("Patient ID:"));
        tfId = new JTextField();
        center.add(tfId);
        p.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        JButton btnDelete = createSmallButton("Delete");
        JButton btnBack = createSmallButton("Back");
        bottom.add(btnDelete); bottom.add(btnBack);
        p.add(bottom, BorderLayout.SOUTH);

        btnDelete.addActionListener(e -> deletePatient());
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

    private void deletePatient() {
        String idText = tfId.getText().trim();
        if (idText.isEmpty()) { JOptionPane.showMessageDialog(this, "Patient ID dalo"); return; }
        int pid;
        try { pid = Integer.parseInt(idText); } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this,"ID number hona chahiye"); return; }

        int ok = JOptionPane.showConfirmDialog(this, "Are you sure to delete patient " + pid + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM patients WHERE patient_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pid);
            int r = ps.executeUpdate();
            if (r>0) JOptionPane.showMessageDialog(this, "Deleted.");
            else JOptionPane.showMessageDialog(this, "Patient not found.");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }
}