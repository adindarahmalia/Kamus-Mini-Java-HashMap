import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class KamusGUI extends JFrame {
    private JComboBox<String> cmbMode;
    private JLabel lblKata;
    private JLabel lblTerjemahan;
    private JTextField txtKata;
    private JTextField txtTerjemahan;
    private JButton btnTerjemahkan;
    private JButton btnReset;
    private KamusService kamusService = new KamusService();

    // Palet warna modern
    private final Color PRIMARY_COLOR = new Color(37, 99, 235);
    private final Color PRIMARY_HOVER = new Color(29, 78, 216);
    private final Color BG_MAIN = new Color(248, 250, 252);
    private final Color BG_READONLY = new Color(241, 245, 249);
    private final Color BORDER_COLOR = new Color(203, 213, 225);
    private final Color TEXT_DARK = new Color(30, 41, 59);
    private final Color TEXT_MUTED = new Color(100, 116, 139);

    public KamusGUI() {
        setTitle("Kamus Mini");
        setSize(460, 385);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        // ================= 1. PANEL HEADER =================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(new EmptyBorder(18, 24, 18, 24));

        JLabel lblJudul = new JLabel("Kamus Mini 2 Arah");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblJudul.setForeground(Color.WHITE);

        JLabel lblSubjudul = new JLabel("Terjemahkan kosakata Inggris ↔ Indonesia secara instan");
        lblSubjudul.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubjudul.setForeground(new Color(219, 234, 254));

        headerPanel.add(lblJudul);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        headerPanel.add(lblSubjudul);
        add(headerPanel, BorderLayout.NORTH);

        // ================= 2. PANEL FORM UTAMA =================
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BG_MAIN);
        formPanel.setBorder(new EmptyBorder(18, 24, 12, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // Label "Arah Terjemahan"
        JLabel lblMode = new JLabel("Arah Terjemahan");
        lblMode.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblMode.setForeground(TEXT_DARK);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 6, 0);
        formPanel.add(lblMode, gbc);

        // JComboBox Pemilihan Mode Bahasa
        String[] mode = {"Inggris -> Indonesia", "Indonesia -> Inggris"};
        cmbMode = new JComboBox<>(mode);
        cmbMode.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbMode.setForeground(TEXT_DARK);
        cmbMode.setBackground(Color.WHITE);
        cmbMode.setFocusable(false);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 14, 0);
        formPanel.add(cmbMode, gbc);

        // Label "Kata"
        lblKata = new JLabel("Kata (Bahasa Inggris)");
        lblKata.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblKata.setForeground(TEXT_DARK);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 6, 0);
        formPanel.add(lblKata, gbc);

        // Input JTextField Kata
        txtKata = new JTextField();
        styleTextField(txtKata, Color.WHITE);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 14, 0);
        formPanel.add(txtKata, gbc);

        // Label "Terjemahan"
        lblTerjemahan = new JLabel("Terjemahan (Bahasa Indonesia)");
        lblTerjemahan.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTerjemahan.setForeground(TEXT_DARK);
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 6, 0);
        formPanel.add(lblTerjemahan, gbc);

        // Output JTextField Terjemahan (Read-only)
        txtTerjemahan = new JTextField();
        txtTerjemahan.setEditable(false);
        styleTextField(txtTerjemahan, BG_READONLY);
        txtTerjemahan.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 0, 0);
        formPanel.add(txtTerjemahan, gbc);

        add(formPanel, BorderLayout.CENTER);

        // ================= 3. PANEL TOMBOL (FOOTER) =================
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(BG_MAIN);
        buttonPanel.setBorder(new EmptyBorder(4, 24, 20, 24));

        // Tombol Reset
        btnReset = new JButton("Reset");
        btnReset.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnReset.setForeground(TEXT_MUTED);
        btnReset.setBackground(Color.WHITE);
        btnReset.setFocusPainted(false);
        btnReset.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnReset.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(8, 16, 8, 16)
        ));

        // Tombol Terjemahkan
        btnTerjemahkan = new JButton("Terjemahkan");
        btnTerjemahkan.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnTerjemahkan.setForeground(Color.WHITE);
        btnTerjemahkan.setBackground(PRIMARY_COLOR);
        btnTerjemahkan.setFocusPainted(false);
        btnTerjemahkan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTerjemahkan.setBorder(new EmptyBorder(9, 20, 9, 20));

        btnTerjemahkan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnTerjemahkan.setBackground(PRIMARY_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnTerjemahkan.setBackground(PRIMARY_COLOR);
            }
        });

        buttonPanel.add(btnReset);
        buttonPanel.add(btnTerjemahkan);
        add(buttonPanel, BorderLayout.SOUTH);

        // ================= 4. EVENT HANDLERS =================
        // Ubah label petunjuk secara dinamis saat mode bahasa diganti
        cmbMode.addActionListener(e -> {
            if (cmbMode.getSelectedIndex() == 0) {
                lblKata.setText("Kata (Bahasa Inggris)");
                lblTerjemahan.setText("Terjemahan (Bahasa Indonesia)");
            } else {
                lblKata.setText("Kata (Bahasa Indonesia)");
                lblTerjemahan.setText("Terjemahan (Bahasa Inggris)");
            }
            txtKata.setText("");
            txtTerjemahan.setText("");
            txtKata.requestFocus();
        });

        // Logika penerjemahan 2 arah
        ActionListener aksiTerjemahkan = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String input = txtKata.getText().trim();
                    String hasil;
                    if (cmbMode.getSelectedIndex() == 0) {
                        hasil = kamusService.cariTerjemahan(input);
                    } else {
                        hasil = kamusService.cariTerjemahanIndoKeInggris(input);
                    }
                    txtTerjemahan.setText(hasil);
                } catch (KataTidakDitemukanException ex) {
                    txtTerjemahan.setText("");
                    JOptionPane.showMessageDialog(
                            KamusGUI.this,
                            ex.getMessage(),
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        };

        btnTerjemahkan.addActionListener(aksiTerjemahkan);
        txtKata.addActionListener(aksiTerjemahkan);

        btnReset.addActionListener(e -> {
            txtKata.setText("");
            txtTerjemahan.setText("");
            txtKata.requestFocus();
        });
    }

    private void styleTextField(JTextField field, Color bgColor) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(TEXT_DARK);
        field.setBackground(bgColor);
        field.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(8, 12, 8, 12)
        ));
    }
}