
package com.mhrs.view;

import com.mhrs.dao.KullaniciDAO;
import com.mhrs.utils.Oturum;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ProfilFrame extends JFrame {

    private final KullaniciDAO dao = new KullaniciDAO();
    private final int kullaniciID = Oturum.getKullaniciID();

    private JTextField txtAd;
    private JTextField txtSoyad;
    private JTextField txtTC;
    private JTextField txtTelefon;
    private JTextField txtEmail;

    private JTextField txtBoy;
    private JTextField txtKilo;
    private JTextField txtYas;

    private JComboBox<String> cmbCinsiyet;
    private JComboBox<String> cmbHastalik;
    private JTextArea txtHastalikAciklama;

    private JPasswordField txtMevcutSifre;
    private JPasswordField txtYeniSifre;
    private JPasswordField txtYeniSifreTekrar;

    private final Color lacivert = new Color(20, 43, 75);
    private final Color mavi = new Color(35, 110, 190);
    private final Color arkaPlan = new Color(245, 248, 252);
    private final Color gri = new Color(100, 110, 125);

    public ProfilFrame() {

        setTitle("MHRS - Profilim");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(850, 650));

        arayuzuOlustur();
        profiliYukle();
    }

    private void arayuzuOlustur() {

        JPanel anaPanel = new JPanel(new BorderLayout());
        anaPanel.setBackground(arkaPlan);

        // ÜST BAŞLIK
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(lacivert);
        ustPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel lblBaslik = new JLabel("Profilim");
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 25));
        lblBaslik.setForeground(Color.WHITE);

        JLabel lblAlt = new JLabel("Kişisel bilgilerinizi ve hesap ayarlarınızı yönetin.");
        lblAlt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblAlt.setForeground(new Color(215, 225, 240));

        JPanel basliklar = new JPanel();
        basliklar.setBackground(lacivert);
        basliklar.setLayout(new BoxLayout(basliklar, BoxLayout.Y_AXIS));
        basliklar.add(lblBaslik);
        basliklar.add(Box.createVerticalStrut(5));
        basliklar.add(lblAlt);

        ustPanel.add(basliklar, BorderLayout.WEST);

        // SEKME PANELİ
        JTabbedPane sekmeler = new JTabbedPane();
        sekmeler.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sekmeler.addTab("Kişisel Bilgiler", kisiselBilgilerPaneli());
        sekmeler.addTab("Şifre Değiştir", sifrePaneli());

        JPanel ortaPanel = new JPanel(new BorderLayout());
        ortaPanel.setBackground(arkaPlan);
        ortaPanel.setBorder(new EmptyBorder(15, 20, 20, 20));
        ortaPanel.add(sekmeler, BorderLayout.CENTER);

        anaPanel.add(ustPanel, BorderLayout.NORTH);
        anaPanel.add(ortaPanel, BorderLayout.CENTER);

        setContentPane(anaPanel);
    }

    // KİŞİSEL BİLGİLER PANELİ
    private JPanel kisiselBilgilerPaneli() {

        JPanel ana = new JPanel(new BorderLayout());
        ana.setBackground(Color.WHITE);
        ana.setBorder(new EmptyBorder(20, 25, 20, 25));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);

        txtAd = yeniTextField();
        txtSoyad = yeniTextField();
        txtTC = yeniTextField();
        txtTelefon = yeniTextField();
        txtEmail = yeniTextField();

        txtTC.setEditable(false);
        txtAd.setEditable(false);
        txtSoyad.setEditable(false);

        txtBoy = yeniTextField();
        txtKilo = yeniTextField();
        txtYas = yeniTextField();

        cmbCinsiyet = new JComboBox<>(new String[]{
                "Seçiniz",
                "Kadın",
                "Erkek",
                "Diğer",
                "Belirtmek istemiyorum"
        });

        cmbHastalik = new JComboBox<>(new String[]{
                "Seçiniz",
                "Hayır",
                "Evet"
        });

        txtHastalikAciklama = new JTextArea(3, 20);
        txtHastalikAciklama.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtHastalikAciklama.setLineWrap(true);
        txtHastalikAciklama.setWrapStyleWord(true);
        txtHastalikAciklama.setBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230))
        );

        cmbHastalik.addActionListener(e -> {
            boolean aktif = "Evet".equals(cmbHastalik.getSelectedItem());
            txtHastalikAciklama.setEnabled(aktif);

            if (!aktif) {
                txtHastalikAciklama.setText("");
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // KİŞİSEL BİLGİLER
        bolumBasligi(form, gbc, "KİŞİSEL BİLGİLER");

        alanEkle(form, gbc, "Ad", txtAd);
        alanEkle(form, gbc, "Soyad", txtSoyad);
        alanEkle(form, gbc, "TC Kimlik No", txtTC);
        alanEkle(form, gbc, "Telefon", txtTelefon);
        alanEkle(form, gbc, "E-posta", txtEmail);

        // SAĞLIK BİLGİLERİ
        bolumBasligi(form, gbc, "SAĞLIK BİLGİLERİ");

        alanEkle(form, gbc, "Boy (cm)", txtBoy);
        alanEkle(form, gbc, "Kilo (kg)", txtKilo);
        alanEkle(form, gbc, "Yaş", txtYas);
        alanEkle(form, gbc, "Cinsiyet", cmbCinsiyet);
        alanEkle(form, gbc, "Bilinen hastalık var mı?", cmbHastalik);
        alanEkle(form, gbc, "Hastalık açıklaması", new JScrollPane(txtHastalikAciklama));

        txtHastalikAciklama.setEnabled(false);

        JScrollPane kaydirma = new JScrollPane(form);
        kaydirma.setBorder(null);
        kaydirma.getVerticalScrollBar().setUnitIncrement(15);

        JButton btnGuncelle = yeniButon("Bilgilerimi Güncelle");

        btnGuncelle.addActionListener(e -> bilgileriGuncelle());

        JPanel altPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        altPanel.setBackground(Color.WHITE);
        altPanel.setBorder(new EmptyBorder(15, 0, 0, 0));
        altPanel.add(btnGuncelle);

        ana.add(kaydirma, BorderLayout.CENTER);
        ana.add(altPanel, BorderLayout.SOUTH);

        return ana;
    }

    // ŞİFRE DEĞİŞTİRME PANELİ
    private JPanel sifrePaneli() {

        JPanel ana = new JPanel(new GridBagLayout());
        ana.setBackground(Color.WHITE);
        ana.setBorder(new EmptyBorder(30, 50, 30, 50));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);

        txtMevcutSifre = yeniPasswordField();
        txtYeniSifre = yeniPasswordField();
        txtYeniSifreTekrar = yeniPasswordField();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;

        alanEkle(form, gbc, "Mevcut Şifre", txtMevcutSifre);
        alanEkle(form, gbc, "Yeni Şifre", txtYeniSifre);
        alanEkle(form, gbc, "Yeni Şifre Tekrar", txtYeniSifreTekrar);

        JButton btnSifreDegistir = yeniButon("Şifremi Değiştir");

        btnSifreDegistir.addActionListener(e -> sifreDegistir());

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        form.add(btnSifreDegistir, gbc);

        ana.add(form);

        return ana;
    }

    // PROFİL BİLGİLERİNİ VERİTABANINDAN YÜKLE
    private void profiliYukle() {

        String[] bilgiler = dao.kullaniciBilgileriniGetir(kullaniciID);

        if (bilgiler == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Kullanıcı bilgileri alınamadı."
            );
            return;
        }

        txtAd.setText(bilgiler[0]);
        txtSoyad.setText(bilgiler[1]);
        txtTC.setText(bilgiler[2]);
        txtTelefon.setText(bilgiler[3]);
        txtEmail.setText(bilgiler[4]);

        String[] saglik = dao.saglikBilgileriniGetir(kullaniciID);

        if (saglik != null) {

            txtBoy.setText(saglik[0] == null ? "" : saglik[0]);
            txtKilo.setText(saglik[1] == null ? "" : saglik[1]);
            txtYas.setText(saglik[2] == null ? "" : saglik[2]);

            if (saglik[3] != null) {
                cmbCinsiyet.setSelectedItem(saglik[3]);
            }

            if (saglik[4] != null) {

                boolean hastalikVar =
                        "1".equals(saglik[4])
                        || "true".equalsIgnoreCase(saglik[4]);

                cmbHastalik.setSelectedItem(hastalikVar ? "Evet" : "Hayır");

                txtHastalikAciklama.setEnabled(hastalikVar);

                txtHastalikAciklama.setText(
                        saglik[5] == null ? "" : saglik[5]
                );
            }
        }
    }

    // KİŞİSEL VE SAĞLIK BİLGİLERİNİ GÜNCELLE
    private void bilgileriGuncelle() {

        try {

            String telefon = txtTelefon.getText().trim();
            String email = txtEmail.getText().trim();

            if (telefon.isEmpty() || email.isEmpty()) {
                mesajGoster("Telefon ve e-posta alanlarını doldurunuz.");
                return;
            }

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

            if ("Seçiniz".equals(cinsiyet)
                    || "Seçiniz".equals(hastalikSecimi)) {
                mesajGoster("Cinsiyet ve hastalık durumunu seçiniz.");
                return;
            }

            boolean hastalikVarMi = "Evet".equals(hastalikSecimi);
            String aciklama = txtHastalikAciklama.getText().trim();

            if (hastalikVarMi && aciklama.isEmpty()) {
                mesajGoster("Hastalık açıklamasını giriniz.");
                return;
            }

            boolean kisiselGuncellendi =
                    dao.kullaniciBilgileriniGuncelle(
                            kullaniciID,
                            telefon,
                            email
                    );

            if (!kisiselGuncellendi) {
                mesajGoster("Kişisel bilgiler güncellenemedi.");
                return;
            }

            boolean saglikGuncellendi =
                    dao.saglikBilgileriniKaydet(
                            kullaniciID,
                            boy,
                            kilo,
                            yas,
                            cinsiyet,
                            hastalikVarMi,
                            aciklama
                    );

            if (saglikGuncellendi) {

                JOptionPane.showMessageDialog(
                        this,
                        "Kişisel ve sağlık bilgileriniz başarıyla güncellendi.",
                        "Başarılı",
                        JOptionPane.INFORMATION_MESSAGE
                );

                profiliYukle();

            } else {

                mesajGoster(
                        "Kişisel bilgiler güncellendi ancak sağlık bilgileri kaydedilemedi."
                );
            }

        } catch (NumberFormatException e) {

            mesajGoster("Boy, kilo ve yaş alanlarına geçerli sayılar giriniz.");

        }
    }

    // ŞİFRE DEĞİŞTİR
    private void sifreDegistir() {

        String mevcut = new String(txtMevcutSifre.getPassword());
        String yeni = new String(txtYeniSifre.getPassword());
        String tekrar = new String(txtYeniSifreTekrar.getPassword());

        if (mevcut.isEmpty() || yeni.isEmpty() || tekrar.isEmpty()) {
            mesajGoster("Lütfen tüm şifre alanlarını doldurunuz.");
            return;
        }

        if (yeni.length() < 6) {
            mesajGoster("Yeni şifre en az 6 karakter olmalıdır.");
            return;
        }

        if (!yeni.equals(tekrar)) {
            mesajGoster("Yeni şifreler birbiriyle eşleşmiyor.");
            return;
        }

        boolean sonuc = dao.sifreDegistir(
                kullaniciID,
                mevcut,
                yeni
        );

        if (sonuc) {

            JOptionPane.showMessageDialog(
                    this,
                    "Şifreniz başarıyla değiştirildi.",
                    "Başarılı",
                    JOptionPane.INFORMATION_MESSAGE
            );

            txtMevcutSifre.setText("");
            txtYeniSifre.setText("");
            txtYeniSifreTekrar.setText("");

        } else {

            mesajGoster("Mevcut şifreniz hatalı veya işlem başarısız.");
        }
    }

    // FORM ALANI OLUŞTUR
    private void alanEkle(
            JPanel panel,
            GridBagConstraints gbc,
            String baslik,
            JComponent alan
    ) {

        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.4;

        JLabel label = new JLabel(baslik);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(lacivert);

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;

        if (alan instanceof JTextField) {
            alan.setPreferredSize(new Dimension(250, 35));
        } else if (alan instanceof JComboBox) {
            alan.setPreferredSize(new Dimension(250, 35));
        } else {
            alan.setPreferredSize(new Dimension(250, 65));
        }

        panel.add(alan, gbc);

        gbc.gridy++;
    }

    private void bolumBasligi(
            JPanel panel,
            GridBagConstraints gbc,
            String baslik
    ) {

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1;

        JLabel label = new JLabel(baslik);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(mavi);
        label.setBorder(new EmptyBorder(15, 5, 8, 5));

        panel.add(label, gbc);

        gbc.gridy++;
    }

    private JTextField yeniTextField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        return field;
    }

    private JPasswordField yeniPasswordField() {

        JPasswordField field = new JPasswordField();

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        return field;
    }

    private JButton yeniButon(String metin) {

        JButton button = new JButton(metin);

        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(mavi);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(220, 42));

        return button;
    }

    private void mesajGoster(String mesaj) {

        JOptionPane.showMessageDialog(
                this,
                mesaj,
                "MHRS Bilgilendirme",
                JOptionPane.WARNING_MESSAGE
        );
    }
}
