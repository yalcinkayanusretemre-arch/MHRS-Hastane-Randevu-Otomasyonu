
package com.mhrs.view;

import com.mhrs.dao.KullaniciDAO;
import com.mhrs.model.Kullanici;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class KayitFrame extends JFrame {

    private JTextField txtAd;
    private JTextField txtSoyad;
    private JTextField txtTC;
    private JTextField txtTelefon;
    private JTextField txtEmail;
    private JPasswordField txtSifre;

    private final Color lacivert = new Color(20, 35, 65);
    private final Color mavi = new Color(35, 115, 210);
    private final Color yazi = new Color(40, 50, 70);
    private final Color gri = new Color(120, 130, 150);

    public KayitFrame() {

        setTitle("MHRS | Hasta Kayıt Portalı");
        setSize(1050, 760);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel anaPanel = new JPanel(new GridLayout(1, 2));
        anaPanel.setBackground(Color.WHITE);

        // SOL TANITIM ALANI
        JPanel solPanel = new JPanel();
        solPanel.setBackground(lacivert);
        solPanel.setLayout(new BoxLayout(solPanel, BoxLayout.Y_AXIS));
        solPanel.setBorder(new EmptyBorder(80, 55, 55, 55));

        JLabel logo = new JLabel("MHRS");
        logo.setFont(new Font("Arial", Font.BOLD, 52));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logoAlt = new JLabel("HASTA RANDEVU PORTALI");
        logoAlt.setFont(new Font("Arial", Font.BOLD, 12));
        logoAlt.setForeground(new Color(160, 190, 225));
        logoAlt.setAlignmentX(Component.LEFT_ALIGNMENT);

        solPanel.add(logo);
        solPanel.add(Box.createVerticalStrut(8));
        solPanel.add(logoAlt);
        solPanel.add(Box.createVerticalStrut(75));

        JLabel baslikSol = new JLabel(
                "<html>Sağlıklı bir yaşam<br>için ilk adım.</html>"
        );

        baslikSol.setFont(new Font("Arial", Font.BOLD, 34));
        baslikSol.setForeground(Color.WHITE);
        baslikSol.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel aciklama = new JLabel(
                "<html><body style='width:320px'>"
                + "MHRS ailesine katılarak sağlık randevularınızı "
                + "kolayca oluşturabilir ve tüm işlemlerinizi "
                + "güvenli bir şekilde yönetebilirsiniz."
                + "</body></html>"
        );

        aciklama.setFont(new Font("Arial", Font.PLAIN, 15));
        aciklama.setForeground(new Color(205, 218, 238));
        aciklama.setAlignmentX(Component.LEFT_ALIGNMENT);

        solPanel.add(baslikSol);
        solPanel.add(Box.createVerticalStrut(22));
        solPanel.add(aciklama);
        solPanel.add(Box.createVerticalGlue());

        JLabel kalp = new JLabel("♥");
        kalp.setFont(new Font("Arial", Font.BOLD, 75));
        kalp.setForeground(new Color(100, 165, 240));
        kalp.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel altBilgi = new JLabel("Güvenli • Kolay • Hızlı");
        altBilgi.setFont(new Font("Arial", Font.BOLD, 13));
        altBilgi.setForeground(new Color(160, 190, 225));
        altBilgi.setAlignmentX(Component.LEFT_ALIGNMENT);

        solPanel.add(kalp);
        solPanel.add(Box.createVerticalStrut(12));
        solPanel.add(altBilgi);

        // SAĞ KAYIT ALANI
        JPanel sagPanel = new JPanel();
        sagPanel.setBackground(Color.WHITE);
        sagPanel.setLayout(new BoxLayout(sagPanel, BoxLayout.Y_AXIS));
        sagPanel.setBorder(new EmptyBorder(35, 55, 30, 55));

        JLabel baslik = new JLabel("Hesap Oluştur");
        baslik.setFont(new Font("Arial", Font.BOLD, 29));
        baslik.setForeground(yazi);
        baslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel altBaslik = new JLabel(
                "Hasta hesabınızı oluşturmak için bilgilerinizi girin."
        );
        altBaslik.setFont(new Font("Arial", Font.PLAIN, 13));
        altBaslik.setForeground(gri);
        altBaslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        sagPanel.add(baslik);
        sagPanel.add(Box.createVerticalStrut(8));
        sagPanel.add(altBaslik);
        sagPanel.add(Box.createVerticalStrut(28));

        txtAd = alanEkle(sagPanel, "Ad");
        txtSoyad = alanEkle(sagPanel, "Soyad");
        txtTC = alanEkle(sagPanel, "T.C. Kimlik Numarası");
        txtTelefon = alanEkle(sagPanel, "Telefon Numarası");
        txtEmail = alanEkle(sagPanel, "E-posta Adresi");

        // ŞİFRE
        JLabel sifreLabel = alanBasligi("Şifre");

        txtSifre = new JPasswordField();
        alanTasarimi(txtSifre);

        sagPanel.add(sifreLabel);
        sagPanel.add(Box.createVerticalStrut(7));
        sagPanel.add(txtSifre);
        sagPanel.add(Box.createVerticalStrut(9));

        // ŞİFRE GÖSTER
        JCheckBox sifreGoster = new JCheckBox("Şifreyi göster");
        sifreGoster.setFont(new Font("Arial", Font.PLAIN, 12));
        sifreGoster.setForeground(gri);
        sifreGoster.setBackground(Color.WHITE);
        sifreGoster.setFocusPainted(false);
        sifreGoster.setAlignmentX(Component.LEFT_ALIGNMENT);

        sifreGoster.addActionListener(e -> {
            if (sifreGoster.isSelected()) {
                txtSifre.setEchoChar((char) 0);
            } else {
                txtSifre.setEchoChar('•');
            }
        });

        sagPanel.add(sifreGoster);
        sagPanel.add(Box.createVerticalStrut(20));

        // KAYIT BUTONU
        JButton btnKaydet = new JButton("Hesabımı Oluştur");
        butonTasarimi(btnKaydet);

        btnKaydet.addActionListener(e -> kayitOl());

        sagPanel.add(btnKaydet);

        // ANA PANEL
        anaPanel.add(solPanel);
        anaPanel.add(sagPanel);

        add(anaPanel);
    }

    // FORM BAŞLIĞI
    private JLabel alanBasligi(String metin) {

        JLabel label = new JLabel(metin);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(yazi);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // FORM ALANI
    private JTextField alanEkle(JPanel panel, String baslik) {

        JLabel label = alanBasligi(baslik);

        JTextField alan = new JTextField();
        alanTasarimi(alan);

        panel.add(label);
        panel.add(Box.createVerticalStrut(7));
        panel.add(alan);
        panel.add(Box.createVerticalStrut(13));

        return alan;
    }

    // ALAN TASARIMI
    private void alanTasarimi(JTextField alan) {

        alan.setMaximumSize(new Dimension(380, 42));
        alan.setPreferredSize(new Dimension(380, 42));
        alan.setFont(new Font("Arial", Font.PLAIN, 14));
        alan.setForeground(yazi);
        alan.setBackground(new Color(248, 250, 253));

        alan.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 228, 240)
                        ),
                        new EmptyBorder(8, 12, 8, 12)
                )
        );

        alan.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // BUTON TASARIMI
    private void butonTasarimi(JButton buton) {

        buton.setMaximumSize(new Dimension(380, 48));
        buton.setPreferredSize(new Dimension(380, 48));
        buton.setBackground(mavi);
        buton.setForeground(Color.WHITE);
        buton.setFont(new Font("Arial", Font.BOLD, 15));
        buton.setFocusPainted(false);
        buton.setBorderPainted(false);
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buton.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // KAYIT İŞLEMİ
    private void kayitOl() {

        String ad = txtAd.getText().trim();
        String soyad = txtSoyad.getText().trim();
        String tc = txtTC.getText().trim();
        String telefon = txtTelefon.getText().trim();
        String email = txtEmail.getText().trim();
        String sifre = new String(txtSifre.getPassword());

        if (ad.isEmpty() || soyad.isEmpty() || tc.isEmpty()
                || telefon.isEmpty() || email.isEmpty() || sifre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lütfen bütün alanları doldurun!"
            );

            return;
        }

        if (!tc.matches("\\d{11}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "TC Kimlik numarası 11 rakam olmalıdır!"
            );

            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Geçerli bir e-posta adresi girin!"
            );

            return;
        }

        if (sifre.length() < 8) {

            JOptionPane.showMessageDialog(
                    this,
                    "Şifre en az 8 karakter olmalıdır!"
            );

            return;
        }

        KullaniciDAO dao = new KullaniciDAO();

        String sifreHash = dao.sifreHashOlustur(sifre);

        Kullanici kullanici = new Kullanici(
                ad,
                soyad,
                tc,
                telefon,
                email,
                sifreHash
        );

        boolean sonuc = dao.kullaniciKaydet(kullanici);

        if (sonuc) {

            JOptionPane.showMessageDialog(
                    this,
                    "Hesabınız başarıyla oluşturuldu!",
                    "Kayıt Başarılı",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Kayıt başarısız!\n"
                    + "Bu TC veya e-posta daha önce kullanılmış olabilir.",
                    "Kayıt Hatası",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
