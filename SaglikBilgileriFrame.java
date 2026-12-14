
package com.mhrs.view;

import com.mhrs.dao.KullaniciDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SaglikBilgileriFrame extends JFrame {

    private final int kullaniciID;
    private final KullaniciDAO dao = new KullaniciDAO();

    private JTextField txtBoy;
    private JTextField txtKilo;
    private JTextField txtYas;
    private JComboBox<String> cmbCinsiyet;
    private JComboBox<String> cmbHastalik;
    private JTextArea txtHastalikAciklama;

    private boolean kaydedildi = false;

    private final Color lacivert = new Color(20, 43, 75);
    private final Color mavi = new Color(35, 110, 190);
    private final Color arkaPlan = new Color(245, 248, 252);

    public SaglikBilgileriFrame(int kullaniciID) {

        this.kullaniciID = kullaniciID;

        setTitle("MHRS - Sağlık Bilgileri");
        setSize(650, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);

        arayuzuOlustur();
    }

    private void arayuzuOlustur() {

        JPanel anaPanel = new JPanel(new BorderLayout());
        anaPanel.setBackground(arkaPlan);

        // ÜST BAŞLIK
        JPanel ustPanel = new JPanel();
        ustPanel.setBackground(lacivert);
        ustPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        ustPanel.setLayout(new BoxLayout(ustPanel, BoxLayout.Y_AXIS));

        JLabel lblBaslik = new JLabel("Sağlık Bilgilerinizi Tamamlayın");
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 23));
        lblBaslik.setForeground(Color.WHITE);
        lblBaslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblAlt = new JLabel(
                "Randevu deneyiminizi iyileştirmek için bilgilerinizi giriniz."
        );
        lblAlt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblAlt.setForeground(new Color(215, 225, 240));
        lblAlt.setAlignmentX(Component.LEFT_ALIGNMENT);

        ustPanel.add(lblBaslik);
        ustPanel.add(Box.createVerticalStrut(10));
        ustPanel.add(lblAlt);

        // FORM
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(25, 35, 25, 35));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(9, 0, 5, 0);

        txtBoy = new JTextField();
        txtKilo = new JTextField();
        txtYas = new JTextField();

        cmbCinsiyet = new JComboBox<>(
                new String[]{"Seçiniz", "Kadın", "Erkek", "Diğer", "Belirtmek istemiyorum"}
        );

        cmbHastalik = new JComboBox<>(
                new String[]{"Seçiniz", "Hayır", "Evet"}
        );

        txtHastalikAciklama = new JTextArea(3, 20);
        txtHastalikAciklama.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtHastalikAciklama.setLineWrap(true);
        txtHastalikAciklama.setWrapStyleWord(true);

        formPanel.add(baslikOlustur("Boy (cm)"), gbc);
        gbc.gridy++;
        formPanel.add(txtBoy, gbc);

        gbc.gridy++;
        formPanel.add(baslikOlustur("Kilo (kg)"), gbc);
        gbc.gridy++;
        formPanel.add(txtKilo, gbc);

        gbc.gridy++;
        formPanel.add(baslikOlustur("Yaş"), gbc);
        gbc.gridy++;
        formPanel.add(txtYas, gbc);

        gbc.gridy++;
        formPanel.add(baslikOlustur("Cinsiyet"), gbc);
        gbc.gridy++;
        formPanel.add(cmbCinsiyet, gbc);

        gbc.gridy++;
        formPanel.add(baslikOlustur("Kronik veya bilinen bir hastalığınız var mı?"), gbc);
        gbc.gridy++;
        formPanel.add(cmbHastalik, gbc);

        gbc.gridy++;
        formPanel.add(baslikOlustur("Hastalık açıklaması (varsa)"), gbc);
        gbc.gridy++;
        formPanel.add(new JScrollPane(txtHastalikAciklama), gbc);

        cmbHastalik.addActionListener(e -> {
            boolean aktif = "Evet".equals(cmbHastalik.getSelectedItem());
            txtHastalikAciklama.setEnabled(aktif);
            if (!aktif) {
                txtHastalikAciklama.setText("");
            }
        });

        txtHastalikAciklama.setEnabled(false);

        // KAYDET BUTONU
        JButton btnKaydet = new JButton("Bilgilerimi Kaydet");
        btnKaydet.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnKaydet.setForeground(Color.WHITE);
        btnKaydet.setBackground(mavi);
        btnKaydet.setFocusPainted(false);
        btnKaydet.setBorderPainted(false);
        btnKaydet.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKaydet.setPreferredSize(new Dimension(220, 45));

        btnKaydet.addActionListener(e -> bilgileriKaydet());

        JPanel altPanel = new JPanel();
        altPanel.setBackground(arkaPlan);
        altPanel.setBorder(new EmptyBorder(15, 20, 20, 20));
        altPanel.add(btnKaydet);

        anaPanel.add(ustPanel, BorderLayout.NORTH);
        anaPanel.add(formPanel, BorderLayout.CENTER);
        anaPanel.add(altPanel, BorderLayout.SOUTH);

        setContentPane(anaPanel);
    }

    private JLabel baslikOlustur(String metin) {

        JLabel label = new JLabel(metin);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(lacivert);

        return label;
    }

    private void bilgileriKaydet() {

        try {

            int boy = Integer.parseInt(txtBoy.getText().trim());
            double kilo = Double.parseDouble(
                    txtKilo.getText().trim().replace(",", ".")
            );
            int yas = Integer.parseInt(txtYas.getText().trim());

            String cinsiyet = (String) cmbCinsiyet.getSelectedItem();
            String hastalikSecimi = (String) cmbHastalik.getSelectedItem();

            if (boy < 50 || boy > 250) {
                mesajGoster("Boy 50 ile 250 cm arasında olmalıdır.");
                return;
            }

            if (kilo < 20 || kilo > 350) {
                mesajGoster("Kilo 20 ile 350 kg arasında olmalıdır.");
                return;
            }

            if (yas < 1 || yas > 120) {
                mesajGoster("Yaş 1 ile 120 arasında olmalıdır.");
                return;
            }

            if ("Seçiniz".equals(cinsiyet)) {
                mesajGoster("Lütfen cinsiyet seçiniz.");
                return;
            }

            if ("Seçiniz".equals(hastalikSecimi)) {
                mesajGoster("Lütfen hastalık durumunuzu seçiniz.");
                return;
            }

            boolean hastalikVarMi = "Evet".equals(hastalikSecimi);
            String aciklama = txtHastalikAciklama.getText().trim();

            if (hastalikVarMi && aciklama.isEmpty()) {
                mesajGoster("Hastalık varsa lütfen açıklama giriniz.");
                return;
            }

            boolean sonuc = dao.saglikBilgileriniKaydet(
                    kullaniciID,
                    boy,
                    kilo,
                    yas,
                    cinsiyet,
                    hastalikVarMi,
                    aciklama
            );

            if (sonuc) {

                kaydedildi = true;

                JOptionPane.showMessageDialog(
                        this,
                        "Sağlık bilgileriniz başarıyla kaydedildi.",
                        "Başarılı",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {
                mesajGoster("Bilgiler kaydedilemedi. Tekrar deneyiniz.");
            }

        } catch (NumberFormatException e) {

            mesajGoster("Boy, kilo ve yaş alanlarına geçerli sayılar giriniz.");

        }
    }

    private void mesajGoster(String mesaj) {

        JOptionPane.showMessageDialog(
                this,
                mesaj,
                "Bilgi",
                JOptionPane.WARNING_MESSAGE
        );
    }

    public boolean isKaydedildi() {
        return kaydedildi;
    }
}
