import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GetAppointmentFrame extends JFrame {
    private JTextField tfPatientId, tfDoctorId, tfDate, tfTime, tfNotes;

    public GetAppointmentFrame() {
        setTitle("Get Appointment");
        setSize(520, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0,102,204));
        add(panel);

        JLabel heading = new JLabel("Get Appointment", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));
        panel.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5,2,10,10));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(10,60,10,60));

        tfPatientId = new JTextField();
        tfDoctorId  = new JTextField();
        tfDate      = new JTextField(); // expect YYYY-MM-DD
        tfTime      = new JTextField(); // expect HH:MM
        tfNotes     = new JTextField();

        form.add(label("Patient ID:")); form.add(tfPatientId);
        form.add(label("Doctor ID:"));  form.add(tfDoctorId);
        form.add(label("Date (YYYY-MM-DD):")); form.add(tfDate);
        form.add(label("Time (HH:MM):"));       form.add(tfTime);
        form.add(label("Notes:"));              form.add(tfNotes);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        JButton btnBook = createSmallButton("Book");
        JButton btnBack = createSmallButton("Back");
        bottom.add(btnBook); bottom.add(btnBack);
        panel.add(bottom, BorderLayout.SOUTH);

        btnBook.addActionListener(e -> bookAppointment());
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

    private void bookAppointment() {
        String pidText = tfPatientId.getText().trim();
        String didText = tfDoctorId.getText().trim();
        String date = tfDate.getText().trim();
        String time = tfTime.getText().trim();
        String notes = tfNotes.getText().trim();

        if (pidText.isEmpty() || didText.isEmpty() || date.isEmpty() || time.isEmpty()) {
            JOptionPane.showMessageDialog(this, "PatientID, DoctorID, Date and Time required.");
            return;
        }
        int pid, did;
        try {
            pid = Integer.parseInt(pidText);
            did = Integer.parseInt(didText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "IDs must be numbers.");
            return;
        }

        // parse datetime
        LocalDateTime dt;
        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            dt = LocalDateTime.parse(date + " " + time, f);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Date/Time format wrong. Use YYYY-MM-DD and HH:MM (24-hour).");
            return;
        }

        String sql = "INSERT INTO appointments (patient_id, doctor_id, appt_datetime, status, notes) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pid);
            ps.setInt(2, did);
            ps.setTimestamp(3, Timestamp.valueOf(dt));
            ps.setString(4, "Scheduled");
            ps.setString(5, notes);
            int r = ps.executeUpdate();
            if (r>0) {
                JOptionPane.showMessageDialog(this, "Appointment booked.");
                tfPatientId.setText(""); tfDoctorId.setText(""); tfDate.setText(""); tfTime.setText(""); tfNotes.setText("");
            } else JOptionPane.showMessageDialog(this, "Booking failed.");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }
}