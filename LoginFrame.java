package com.mhrs.view;

import com.mhrs.dao.KullaniciDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import com.mhrs.utils.Oturum;
import com.mhrs.dao.KullaniciDAO;
import com.mhrs.utils.Oturum;
import com.mhrs.view.AnaPanelFrame;
import com.mhrs.view.SaglikBilgileriFrame;
public class LoginFrame extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtSifre;

    private final Color lacivert = new Color(20, 35, 65);
    private final Color mavi = new Color(35, 115, 210);
    private final Color yazi = new Color(40, 50, 70);
    private final Color gri = new Color(120, 130, 150);

    public LoginFrame() {

        setTitle("MHRS | Hasta Giriş Portalı");
        setSize(1050, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel anaPanel = new JPanel(new GridLayout(1, 2));
        anaPanel.setBackground(Color.WHITE);

        // SOL KARŞILAMA ALANI
        JPanel solPanel = new JPanel();
        solPanel.setBackground(lacivert);
        solPanel.setLayout(new BoxLayout(solPanel, BoxLayout.Y_AXIS));
        solPanel.setBorder(new EmptyBorder(75, 55, 55, 55));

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

        JLabel hosgeldin = new JLabel(
                "<html>Sağlığınız için<br>doğru yerdesiniz.</html>"
        );
        hosgeldin.setFont(new Font("Arial", Font.BOLD, 34));
        hosgeldin.setForeground(Color.WHITE);
        hosgeldin.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel aciklama = new JLabel(
                "<html><body style='width:320px'>"
                        + "MHRS Hasta Randevu Sistemi ile hastane, "
                        + "branş ve doktor seçiminizi kolayca yapabilir, "
                        + "randevularınızı tek bir yerden yönetebilirsiniz."
                        + "</body></html>"
        );
        aciklama.setFont(new Font("Arial", Font.PLAIN, 15));
        aciklama.setForeground(new Color(205, 218, 238));
        aciklama.setAlignmentX(Component.LEFT_ALIGNMENT);

        solPanel.add(hosgeldin);
        solPanel.add(Box.createVerticalStrut(22));
        solPanel.add(aciklama);
        solPanel.add(Box.createVerticalGlue());

        JLabel saglikIkon = new JLabel("♥");
        saglikIkon.setFont(new Font("Arial", Font.BOLD, 75));
        saglikIkon.setForeground(new Color(100, 165, 240));
        saglikIkon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel altBilgi = new JLabel("Güvenli • Kolay • Hızlı");
        altBilgi.setFont(new Font("Arial", Font.BOLD, 13));
        altBilgi.setForeground(new Color(160, 190, 225));
        altBilgi.setAlignmentX(Component.LEFT_ALIGNMENT);

        solPanel.add(saglikIkon);
        solPanel.add(Box.createVerticalStrut(12));
        solPanel.add(altBilgi);

        // SAĞ GİRİŞ ALANI
        JPanel sagPanel = new JPanel();
        sagPanel.setBackground(Color.WHITE);
        sagPanel.setLayout(new BoxLayout(sagPanel, BoxLayout.Y_AXIS));
        sagPanel.setBorder(new EmptyBorder(85, 65, 65, 65));

        JLabel baslik = new JLabel("Tekrar Hoş Geldiniz");
        baslik.setFont(new Font("Arial", Font.BOLD, 29));
        baslik.setForeground(yazi);
        baslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel altBaslik = new JLabel(
                "Devam etmek için hesabınıza giriş yapın."
        );
        altBaslik.setFont(new Font("Arial", Font.PLAIN, 14));
        altBaslik.setForeground(gri);
        altBaslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        sagPanel.add(baslik);
        sagPanel.add(Box.createVerticalStrut(10));
        sagPanel.add(altBaslik);
        sagPanel.add(Box.createVerticalStrut(45));

        // E-POSTA
        JLabel emailLabel = alanBasligi("E-posta adresi");
        txtEmail = new JTextField();
        alanTasarimi(txtEmail);

        sagPanel.add(emailLabel);
        sagPanel.add(Box.createVerticalStrut(10));
        sagPanel.add(txtEmail);
        sagPanel.add(Box.createVerticalStrut(23));

        // ŞİFRE
        JLabel sifreLabel = alanBasligi("Şifre");
        txtSifre = new JPasswordField();
        alanTasarimi(txtSifre);

        sagPanel.add(sifreLabel);
        sagPanel.add(Box.createVerticalStrut(10));
        sagPanel.add(txtSifre);
        sagPanel.add(Box.createVerticalStrut(12));

        // ŞİFRE GÖSTER + ŞİFREMİ UNUTTUM
        JPanel sifreAltPanel = new JPanel(new BorderLayout());
        sifreAltPanel.setBackground(Color.WHITE);
        sifreAltPanel.setMaximumSize(new Dimension(380, 30));
        sifreAltPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JCheckBox sifreGoster = new JCheckBox("Şifreyi göster");
        sifreGoster.setFont(new Font("Arial", Font.PLAIN, 12));
        sifreGoster.setForeground(gri);
        sifreGoster.setBackground(Color.WHITE);
        sifreGoster.setFocusPainted(false);

        sifreGoster.addActionListener(e -> {
            if (sifreGoster.isSelected()) {
                txtSifre.setEchoChar((char) 0);
            } else {
                txtSifre.setEchoChar('•');
            }
        });

        JButton btnSifremiUnuttum = new JButton("Şifremi Unuttum?");
        btnSifremiUnuttum.setFont(new Font("Arial", Font.BOLD, 12));
        btnSifremiUnuttum.setForeground(mavi);
        btnSifremiUnuttum.setBackground(Color.WHITE);
        btnSifremiUnuttum.setBorderPainted(false);
        btnSifremiUnuttum.setFocusPainted(false);
        btnSifremiUnuttum.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSifremiUnuttum.addActionListener(e -> sifreSifirlamaPenceresi());

        sifreAltPanel.add(sifreGoster, BorderLayout.WEST);
        sifreAltPanel.add(btnSifremiUnuttum, BorderLayout.EAST);

        sagPanel.add(sifreAltPanel);
        sagPanel.add(Box.createVerticalStrut(25));

        // GİRİŞ BUTONU
        JButton btnGiris = new JButton("Giriş Yap");
        butonTasarimi(btnGiris, mavi, Color.WHITE);
        btnGiris.addActionListener(e -> girisYap());

        sagPanel.add(btnGiris);
        sagPanel.add(Box.createVerticalStrut(22));

        // KAYIT ALANI
        JPanel kayitPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0)
        );
        kayitPanel.setBackground(Color.WHITE);
        kayitPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel kayitYazi = new JLabel("Henüz hesabınız yok mu? ");
        kayitYazi.setFont(new Font("Arial", Font.PLAIN, 13));
        kayitYazi.setForeground(gri);

        JButton btnKayit = new JButton("Hesap Oluştur");
        btnKayit.setFont(new Font("Arial", Font.BOLD, 13));
        btnKayit.setForeground(mavi);
        btnKayit.setBackground(Color.WHITE);
        btnKayit.setBorderPainted(false);
        btnKayit.setFocusPainted(false);
        btnKayit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKayit.addActionListener(e -> new KayitFrame().setVisible(true));

        kayitPanel.add(kayitYazi);
        kayitPanel.add(btnKayit);
        sagPanel.add(kayitPanel);

        getRootPane().setDefaultButton(btnGiris);

        anaPanel.add(solPanel);
        anaPanel.add(sagPanel);
        add(anaPanel);
    }

    // ŞİFRE SIFIRLAMA PENCERESİ
    private void sifreSifirlamaPenceresi() {

        JDialog dialog = new JDialog(this, "Şifremi Unuttum", true);
        dialog.setSize(480, 570);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(30, 38, 30, 38));

        JLabel baslik = new JLabel("Yeni Şifre Oluştur");
        baslik.setFont(new Font("Arial", Font.BOLD, 25));
        baslik.setForeground(yazi);
        baslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel aciklama = new JLabel(
                "<html><body style='width:330px'>"
                        + "Hesabınızı doğrulamak için kayıtlı e-posta "
                        + "adresinizi ve T.C. kimlik numaranızı girin."
                        + "</body></html>"
        );
        aciklama.setFont(new Font("Arial", Font.PLAIN, 12));
        aciklama.setForeground(gri);
        aciklama.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField email = new JTextField();
        JTextField tcNo = new JTextField();
        JPasswordField yeniSifre = new JPasswordField();
        JPasswordField yeniSifreTekrar = new JPasswordField();

        alanTasarimi(email);
        alanTasarimi(tcNo);
        alanTasarimi(yeniSifre);
        alanTasarimi(yeniSifreTekrar);

        panel.add(baslik);
        panel.add(Box.createVerticalStrut(10));
        panel.add(aciklama);
        panel.add(Box.createVerticalStrut(25));

        panel.add(alanBasligi("Kayıtlı e-posta adresiniz"));
        panel.add(Box.createVerticalStrut(7));
        panel.add(email);
        panel.add(Box.createVerticalStrut(15));

        panel.add(alanBasligi("T.C. Kimlik Numaranız"));
        panel.add(Box.createVerticalStrut(7));
        panel.add(tcNo);
        panel.add(Box.createVerticalStrut(15));

        panel.add(alanBasligi("Yeni şifreniz"));
        panel.add(Box.createVerticalStrut(7));
        panel.add(yeniSifre);
        panel.add(Box.createVerticalStrut(15));

        panel.add(alanBasligi("Yeni şifreniz (Tekrar)"));
        panel.add(Box.createVerticalStrut(7));
        panel.add(yeniSifreTekrar);
        panel.add(Box.createVerticalStrut(25));

        JButton btnSifirla = new JButton("Şifremi Yenile");
        butonTasarimi(btnSifirla, mavi, Color.WHITE);

        btnSifirla.addActionListener(e -> {

            String girilenEmail = email.getText().trim();
            String girilenTc = tcNo.getText().trim();
            String sifre1 = new String(yeniSifre.getPassword());
            String sifre2 = new String(yeniSifreTekrar.getPassword());

            if (girilenEmail.isEmpty() || girilenTc.isEmpty()
                    || sifre1.isEmpty() || sifre2.isEmpty()) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Lütfen tüm alanları doldurun.",
                        "Eksik Bilgi",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (!girilenEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Geçerli bir e-posta adresi girin."
                );
                return;
            }

            if (!girilenTc.matches("\\d{11}")) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "T.C. kimlik numarası 11 rakamdan oluşmalıdır."
                );
                return;
            }

            if (sifre1.length() < 8) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Yeni şifreniz en az 8 karakter olmalıdır."
                );
                return;
            }

            if (!sifre1.equals(sifre2)) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Girdiğiniz yeni şifreler birbiriyle uyuşmuyor."
                );
                return;
            }

            int onay = JOptionPane.showConfirmDialog(
                    dialog,
                    "Şifrenizi yenilemek istediğinize emin misiniz?",
                    "Şifre Yenileme",
                    JOptionPane.YES_NO_OPTION
            );

            if (onay != JOptionPane.YES_OPTION) {
                return;
            }

            boolean sonuc = new KullaniciDAO().sifreSifirla(
                    girilenEmail,
                    girilenTc,
                    sifre1
            );

            if (sonuc) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Şifreniz başarıyla yenilendi. Yeni şifrenizle giriş yapabilirsiniz.",
                        "İşlem Başarılı",
                        JOptionPane.INFORMATION_MESSAGE
                );

                txtEmail.setText(girilenEmail);
                txtSifre.setText("");
                dialog.dispose();

            } else {
                JOptionPane.showMessageDialog(
                        dialog,
                        "E-posta ve T.C. kimlik numarası eşleşmedi veya hesap aktif değil.",
                        "Şifre Yenilenemedi",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        panel.add(btnSifirla);

        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    private JLabel alanBasligi(String metin) {

        JLabel label = new JLabel(metin);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(yazi);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void alanTasarimi(JTextField alan) {

        alan.setMaximumSize(new Dimension(380, 48));
        alan.setPreferredSize(new Dimension(380, 48));
        alan.setFont(new Font("Arial", Font.PLAIN, 15));
        alan.setForeground(yazi);
        alan.setBackground(new Color(248, 250, 253));
        alan.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(220, 228, 240)),
                        new EmptyBorder(10, 13, 10, 13)
                )
        );
        alan.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void butonTasarimi(
            JButton buton,
            Color arkaPlan,
            Color onPlan) {

        buton.setMaximumSize(new Dimension(380, 50));
        buton.setPreferredSize(new Dimension(380, 50));
        buton.setBackground(arkaPlan);
        buton.setForeground(onPlan);
        buton.setFont(new Font("Arial", Font.BOLD, 15));
        buton.setFocusPainted(false);
        buton.setBorderPainted(false);
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buton.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

   private void girisYap() {

    String email = txtEmail.getText().trim();
    String sifre = new String(txtSifre.getPassword());

    if (email.isEmpty() || sifre.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Lütfen e-posta ve şifre alanlarını doldurunuz.",
                "Eksik Bilgi",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    KullaniciDAO dao = new KullaniciDAO();

    if (dao.girisYap(email, sifre)) {

        int kullaniciID = Oturum.getKullaniciID();

        // SAĞLIK BİLGİLERİ KONTROLÜ
        if (!dao.saglikBilgileriTamamMi(kullaniciID)) {

            SaglikBilgileriFrame saglikFrame =
                    new SaglikBilgileriFrame(kullaniciID);

            saglikFrame.setVisible(true);

            // Kullanıcı formu kaydetmeden kapatırsa
            if (!saglikFrame.isKaydedildi()) {

                Oturum.oturumuKapat();

                return;
            }
        }

        // SAĞLIK BİLGİLERİ TAMAMSA ANA PANEL
        dispose();

        AnaPanelFrame anaPanel = new AnaPanelFrame();
        anaPanel.setVisible(true);

    } else {

        JOptionPane.showMessageDialog(
                this,
                "E-posta veya şifre hatalı!",
                "Giriş Başarısız",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
}
