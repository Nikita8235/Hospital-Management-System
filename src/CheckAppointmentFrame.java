import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class CheckAppointmentFrame extends JFrame {
    private DefaultTableModel model;

    public CheckAppointmentFrame() {
        setTitle("Check Appointments");
        setSize(900, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(0,102,204));
        add(p);

        JLabel heading = new JLabel("Check Appointments", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));
        p.add(heading, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Patient ID","Patient Name","Doctor ID","Doctor Name","DateTime","Status","Notes"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        JTable table = new JTable(model);
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        JButton btnRefresh = createSmallButton("Refresh");
        JButton btnBack = createSmallButton("Back");
        bottom.add(btnRefresh); bottom.add(btnBack);
        p.add(bottom, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> loadAppointments());
        btnBack.addActionListener(e -> dispose());

        loadAppointments();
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

    private void loadAppointments() {
        model.setRowCount(0);
        String sql = "SELECT a.id, a.patient_id, p.name as patient_name, a.doctor_id, d.name as doctor_name, a.appt_datetime, a.status, a.notes " +
                     "FROM appointments a " +
                     "LEFT JOIN patients p ON a.patient_id = p.patient_id " +
                     "LEFT JOIN doctors d ON a.doctor_id = d.doctor_id " +
                     "ORDER BY a.appt_datetime";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getString("patient_name"),
                        rs.getInt("doctor_id"),
                        rs.getString("doctor_name"),
                        rs.getTimestamp("appt_datetime"),
                        rs.getString("status"),
                        rs.getString("notes")
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }
}