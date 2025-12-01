import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewDoctorFrame extends JFrame {
    private DefaultTableModel model;

    public ViewDoctorFrame() {
        setTitle("View Doctors");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(0,102,204));
        add(p);

        JLabel heading = new JLabel("View Doctors", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));
        p.add(heading, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Name","Speciality","Phone"}, 0) {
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

        btnRefresh.addActionListener(e -> loadDoctors());
        btnBack.addActionListener(e -> dispose());

        loadDoctors();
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

    private void loadDoctors() {
        model.setRowCount(0);
        String sql = "SELECT doctor_id, name, speciality, phone FROM doctors ORDER BY doctor_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("doctor_id"), rs.getString("name"), rs.getString("speciality"), rs.getString("phone")});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }
}