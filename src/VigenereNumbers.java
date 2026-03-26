import javax.swing.*;
import java.awt.*;

public class VigenereNumbers extends JFrame {

    public static void main(String[] args) {
        new VigenereNumbers().setVisible(true);
    }

    JTextArea inputArea = new JTextArea();
    JTextField keyField = new JTextField(10);
    JTextArea outputArea = new JTextArea();
    JButton btnEncrypt = new JButton("Enkripsi (Acak)");
    JButton btnDecrypt = new JButton("Dekripsi (Buka)");

    public VigenereNumbers() {
        setTitle("Sandi Vigenere");
        setSize(320, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(6, 1, 5, 5));

        add(new JLabel("1. Masukkan Pesan di sini:", SwingConstants.CENTER));
        add(new JScrollPane(inputArea));

        JPanel keyPanel = new JPanel();
        keyPanel.add(new JLabel("2. Kunci (Huruf/Angka):", SwingConstants.CENTER));
        keyPanel.add(keyField);
        add(keyPanel);

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnEncrypt);
        btnPanel.add(btnDecrypt);
        add(btnPanel);

        add(new JLabel("3. Hasil:", SwingConstants.CENTER));
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea));

        btnEncrypt.addActionListener(e -> {
            String hasil = prosesSandi(inputArea.getText(), keyField.getText(), true);
            outputArea.setText(hasil);
        });

        btnDecrypt.addActionListener(e -> {
            String hasil = prosesSandi(inputArea.getText(), keyField.getText(), false);
            outputArea.setText(hasil);
        });
    }

    private String prosesSandi(String pesan, String kunci, boolean isEncrypt) {
        if (pesan.isEmpty() || kunci.isEmpty()) return "Pesan dan Kunci harus diisi!";

        StringBuilder hasil = new StringBuilder();
        pesan = pesan.toUpperCase();
        kunci = kunci.toUpperCase();
        int indexKunci = 0;

        for (int i = 0; i < pesan.length(); i++) {
            char huruf = pesan.charAt(i);

            boolean isHuruf = (huruf >= 'A' && huruf <= 'Z');
            boolean isAngka = (huruf >= '0' && huruf <= '9');

            if (isHuruf || isAngka) {

                int p;
                if (isHuruf) {
                    p = huruf - 'A';
                } else {
                    p = huruf - '0' + 26;
                }

                char charKunci = kunci.charAt(indexKunci % kunci.length());
                int k = 0;
                if (charKunci >= 'A' && charKunci <= 'Z') {
                    k = charKunci - 'A';
                } else if (charKunci >= '0' && charKunci <= '9') {
                    k = charKunci - '0' + 26;
                }

                int rumus;
                if (isEncrypt) {
                    rumus = (p + k) % 36;
                } else {
                    rumus = (p - k + 36) % 36;
                }

                if (rumus < 26) {
                    hasil.append((char) (rumus + 'A'));
                } else {
                    hasil.append((char) ((rumus - 26) + '0'));
                }

                indexKunci++;
            } else {
                hasil.append(huruf);
            }
        }
        return hasil.toString();
    }
}