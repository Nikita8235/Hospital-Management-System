import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Hospital Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(740, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(0, 102, 204));
        add(mainPanel);

        JLabel heading = new JLabel("Hospital Management System", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(4, 2, 18, 18));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(10, 140, 40, 140));

        JButton btnAddPatient       = createSmallButton("Add Patient");
        JButton btnSearchDoctor     = createSmallButton("Search Doctor");
        JButton btnSearchPatient    = createSmallButton("Search Patient");
        JButton btnViewDoctor       = createSmallButton("View Doctor");
        JButton btnDeletePatient    = createSmallButton("Delete Patient");
        JButton btnGetAppointment   = createSmallButton("Get Appointment");
        JButton btnViewPatient      = createSmallButton("View Patient");
        JButton btnCheckAppointment = createSmallButton("Check Appointment");

        center.add(btnAddPatient);
        center.add(btnSearchDoctor);
        center.add(btnSearchPatient);
        center.add(btnViewDoctor);
        center.add(btnDeletePatient);
        center.add(btnGetAppointment);
        center.add(btnViewPatient);
        center.add(btnCheckAppointment);

        mainPanel.add(center, BorderLayout.CENTER);

        // Actions
        btnAddPatient.addActionListener(e -> new AddPatientFrame().setVisible(true));
        btnSearchDoctor.addActionListener(e -> new SearchDoctorFrame().setVisible(true));
        btnSearchPatient.addActionListener(e -> new SearchPatientFrame().setVisible(true));
        btnViewDoctor.addActionListener(e -> new ViewDoctorFrame().setVisible(true));
        btnDeletePatient.addActionListener(e -> new DeletePatientFrame().setVisible(true));
        btnGetAppointment.addActionListener(e -> new GetAppointmentFrame().setVisible(true));
        btnViewPatient.addActionListener(e -> new ViewPatientFrame().setVisible(true));
        btnCheckAppointment.addActionListener(e -> new CheckAppointmentFrame().setVisible(true));
    }

    private JButton createSmallButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(0, 102, 204));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 18, 6, 18));
        return btn;
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}