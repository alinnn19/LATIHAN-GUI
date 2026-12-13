import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DaftarPasienRS {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Form Pendaftaran Pasien");
        frame.setSize(520, 340); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel panelForm = new JPanel(new GridLayout(4, 2, 12, 12));
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 25, 15, 25));

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));

        JLabel lblNama = new JLabel("Nama Pasien:");
        JTextField txtNama = new JTextField();

        JLabel lblKeluhan = new JLabel("Keluhan:");
        JTextField txtKeluhan = new JTextField();

        JLabel lblPoli = new JLabel("Poli Tujuan:");
        String[] poli = {"Poli Umum", "Poli Gigi", "Poli Anak"};
        JComboBox<String> cbPoli = new JComboBox<>(poli);

        JLabel lblStatusJudul = new JLabel("Status:");
        JLabel lblStatus = new JLabel("-");

        JButton btnDaftar = new JButton("Daftar");
        JButton btnReset = new JButton("Reset");

        panelForm.add(lblNama);
        panelForm.add(txtNama);
        panelForm.add(lblKeluhan);
        panelForm.add(txtKeluhan);
        panelForm.add(lblPoli);
        panelForm.add(cbPoli);
        panelForm.add(lblStatusJudul);
        panelForm.add(lblStatus);

        panelTombol.add(btnDaftar);
        panelTombol.add(btnReset);

        btnDaftar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nama = txtNama.getText();
                String tujuan = (String) cbPoli.getSelectedItem();
                if (nama.isEmpty()) {
                    lblStatus.setText("Nama belum diisi!");
                } else {
                    lblStatus.setText(nama + " terdaftar di " + tujuan);
                }
            }
        });

        btnReset.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                txtNama.setText("");
                txtKeluhan.setText("");
                cbPoli.setSelectedIndex(0);
                lblStatus.setText("-");
            }
        });

        frame.add(panelForm, BorderLayout.CENTER);
        frame.add(panelTombol, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }
}
