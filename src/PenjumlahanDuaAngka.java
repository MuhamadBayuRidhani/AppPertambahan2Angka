import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PenjumlahanDuaAngka extends JFrame {
    private JTextField txtAngka1, txtAngka2, txtHasil;
    private JButton btnTambah, btnReset, btnKeluar;

    public PenjumlahanDuaAngka() {
        setTitle("Program Pertambahan Dua Angka");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // agar tampil di tengah layar
        setLayout(new GridBagLayout());

        // Gunakan GridBagConstraints untuk pengaturan posisi
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8); // jarak antar komponen
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Komponen label dan input
        JLabel lblAngka1 = new JLabel("Angka Pertama:");
        JLabel lblAngka2 = new JLabel("Angka Kedua:");
        JLabel lblHasil  = new JLabel("Hasil:");

        txtAngka1 = new JTextField(10);
        txtAngka2 = new JTextField(10);
        txtHasil  = new JTextField(10);
        txtHasil.setEditable(false);

        btnTambah = new JButton("Tambah");
        btnReset  = new JButton("Reset");
        btnKeluar = new JButton("Keluar");

        // Baris 1 - Angka Pertama
        gbc.gridx = 0; gbc.gridy = 0;
        add(lblAngka1, gbc);
        gbc.gridx = 1;
        add(txtAngka1, gbc);

        // Baris 2 - Angka Kedua
        gbc.gridx = 0; gbc.gridy = 1;
        add(lblAngka2, gbc);
        gbc.gridx = 1;
        add(txtAngka2, gbc);

        // Baris 3 - Hasil
        gbc.gridx = 0; gbc.gridy = 2;
        add(lblHasil, gbc);
        gbc.gridx = 1;
        add(txtHasil, gbc);

        // Baris 4 - Tombol
        JPanel panelTombol = new JPanel(new FlowLayout());
        panelTombol.add(btnTambah);
        panelTombol.add(btnReset);
        panelTombol.add(btnKeluar);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(panelTombol, gbc);

        // Aksi tombol
        btnTambah.addActionListener(e -> {
            try {
                double angka1 = Double.parseDouble(txtAngka1.getText());
                double angka2 = Double.parseDouble(txtAngka2.getText());
                double hasil = angka1 + angka2;
                txtHasil.setText(String.valueOf(hasil));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Masukkan hanya angka!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnReset.addActionListener(e -> {
            txtAngka1.setText("");
            txtAngka2.setText("");
            txtHasil.setText("");
            txtAngka1.requestFocus();
        });

        btnKeluar.addActionListener(e -> System.exit(0));

        // Tampilkan
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PenjumlahanDuaAngka::new);
    }
}
