import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchDoctorFrame extends JFrame {
    private JTextField tfName;
    private DefaultTableModel model;

    public SearchDoctorFrame() {
        setTitle("Search Doctor");
        setSize(600, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0,102,204));
        add(panel);

        JLabel heading = new JLabel("Search Doctor", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));
        panel.add(heading, BorderLayout.NORTH);

        JPanel top = new JPanel(new GridLayout(1,3,8,8));
        top.setOpaque(false);
        top.setBorder(BorderFactory.createEmptyBorder(10,60,10,60));
        top.add(label("Doctor Name:"));
        tfName = new JTextField();
        top.add(tfName);
        JButton btnSearch = createSmallButton("Search");
        top.add(btnSearch);
        panel.add(top, BorderLayout.CENTER);

        model = new DefaultTableModel(new String[]{"ID","Name","Speciality","Phone"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        JTable table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.SOUTH);

        btnSearch.addActionListener(e -> searchDoctors());
        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        JButton btnBack = createSmallButton("Back");
        bottom.add(btnBack);
        panel.add(bottom, BorderLayout.PAGE_END);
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

    private void searchDoctors() {
        String name = tfName.getText().trim();
        model.setRowCount(0);
        String sql = "SELECT doctor_id, name, speciality, phone FROM doctors WHERE name LIKE ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{rs.getInt("doctor_id"), rs.getString("name"), rs.getString("speciality"), rs.getString("phone")});
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }
}