import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CekBilangan extends JFrame {
    // Komponen GUI
    private JTextField inputA, inputB, inputC;
    private JLabel labelHasil;
    private JButton btnProses;

    public CekBilangan() {
        // Pengaturan Jendela
        setTitle("Cek Bilangan Terbesar & Terkecil");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Inisialisasi Komponen
        add(new JLabel(" Masukkan Nilai A:"));
        inputA = new JTextField();
        add(inputA);

        add(new JLabel(" Masukkan Nilai B:"));
        inputB = new JTextField();
        add(inputB);

        add(new JLabel(" Masukkan Nilai C:"));
        inputC = new JTextField();
        add(inputC);

        btnProses = new JButton("Cek Hasil");
        add(btnProses);

        labelHasil = new JLabel(" Hasil akan muncul di sini");
        add(labelHasil);

        // Logika saat tombol diklik
        btnProses.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double a = Double.parseDouble(inputA.getText());
                    double b = Double.parseDouble(inputB.getText());
                    double c = Double.parseDouble(inputC.getText());

                    // Mencari Terbesar & Terkecil
                    double terbesar = Math.max(a, Math.max(b, c));
                    double terkecil = Math.min(a, Math.min(b, c));

                    labelHasil.setText("<html>Terbesar: " + terbesar + "<br>Terkecil: " + terkecil + "</html>");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Tolong masukkan angka yang valid!");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new CekBilangan();
    }
}