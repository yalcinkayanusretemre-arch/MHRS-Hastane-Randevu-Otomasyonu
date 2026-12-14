
package com.mhrs.view;

import com.mhrs.dao.RandevuDAO;
import com.mhrs.dao.RandevuDAO.Secim;
import com.mhrs.utils.Oturum;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RandevuFrame extends JFrame {

    private JComboBox<Secim> cmbHastane;
    private JComboBox<Secim> cmbBrans;
    private JComboBox<Secim> cmbDoktor;

    private JSpinner tarihSecici;
    private JComboBox<String> cmbSaat;

    private final RandevuDAO dao = new RandevuDAO();

    private final Color lacivert = new Color(20, 35, 65);
    private final Color mavi = new Color(35, 115, 210);
    private final Color acikGri = new Color(245, 247, 250);
    private final Color yaziRengi = new Color(45, 55, 72);

    public RandevuFrame() {

        setTitle("MHRS - Randevu Alma");
        setSize(1100, 760);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(950, 680));

        JPanel anaPanel = new JPanel(new BorderLayout());
        anaPanel.setBackground(Color.WHITE);

        // SOL TANITIM PANELİ
        JPanel solPanel = new JPanel();
        solPanel.setLayout(new BoxLayout(solPanel, BoxLayout.Y_AXIS));
        solPanel.setBackground(lacivert);
        solPanel.setPreferredSize(new Dimension(350, 700));
        solPanel.setBorder(new EmptyBorder(55, 35, 40, 35));

        JLabel logo = new JLabel("MHRS");
        logo.setFont(new Font("Arial", Font.BOLD, 38));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel altBaslik = new JLabel("Merkezi Hekim");
        altBaslik.setFont(new Font("Arial", Font.BOLD, 24));
        altBaslik.setForeground(Color.WHITE);
        altBaslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel altBaslik2 = new JLabel("Randevu Sistemi");
        altBaslik2.setFont(new Font("Arial", Font.BOLD, 24));
        altBaslik2.setForeground(Color.WHITE);
        altBaslik2.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel aciklama = new JLabel(
                "<html>Sağlık hizmetlerine<br>" +
                "kolayca ulaşın. Size uygun<br>" +
                "hastane, doktor ve saati<br>" +
                "seçerek randevunuzu oluşturun.</html>"
        );
        aciklama.setFont(new Font("Arial", Font.PLAIN, 16));
        aciklama.setForeground(new Color(210, 220, 235));
        aciklama.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel bilgi = new JLabel(
                "<html><b>Randevu alırken dikkat edin</b><br><br>" +
                "• Doğru hastaneyi seçin.<br>" +
                "• İstediğiniz branşı belirleyin.<br>" +
                "• Uygun doktoru seçin.<br>" +
                "• Boş saatlerden birini tercih edin.</html>"
        );
        bilgi.setFont(new Font("Arial", Font.PLAIN, 14));
        bilgi.setForeground(Color.WHITE);
        bilgi.setAlignmentX(Component.LEFT_ALIGNMENT);

        solPanel.add(logo);
        solPanel.add(Box.createVerticalStrut(45));
        solPanel.add(altBaslik);
        solPanel.add(Box.createVerticalStrut(5));
        solPanel.add(altBaslik2);
        solPanel.add(Box.createVerticalStrut(25));
        solPanel.add(aciklama);
        solPanel.add(Box.createVerticalStrut(65));
        solPanel.add(bilgi);

        // SAĞ FORM PANELİ
        JPanel sagPanel = new JPanel(new BorderLayout());
        sagPanel.setBackground(acikGri);
        sagPanel.setBorder(new EmptyBorder(35, 45, 35, 45));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        JLabel baslik = new JLabel("Randevu Oluştur");
        baslik.setFont(new Font("Arial", Font.BOLD, 30));
        baslik.setForeground(lacivert);
        baslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel aciklama2 = new JLabel(
                "Randevu bilgilerinizi eksiksiz doldurun."
        );
        aciklama2.setFont(new Font("Arial", Font.PLAIN, 14));
        aciklama2.setForeground(Color.GRAY);
        aciklama2.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(baslik);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(aciklama2);
        formPanel.add(Box.createVerticalStrut(30));

        // SEÇİM ALANLARI
        cmbHastane = new JComboBox<>();
        cmbBrans = new JComboBox<>();
        cmbDoktor = new JComboBox<>();
        cmbSaat = new JComboBox<>();

        alanStili(cmbHastane);
        alanStili(cmbBrans);
        alanStili(cmbDoktor);
        alanStili(cmbSaat);

        // TARİH SEÇİCİ
        tarihSecici = new JSpinner(new SpinnerDateModel());

        tarihSecici.setEditor(
                new JSpinner.DateEditor(tarihSecici, "dd.MM.yyyy")
        );

        tarihSecici.setValue(
                Date.from(
                        LocalDate.now()
                                .plusDays(1)
                                .atStartOfDay(ZoneId.systemDefault())
                                .toInstant()
                )
        );

        alanStili(tarihSecici);

        alanEkle(formPanel, "Hastane Seçimi", cmbHastane);
        alanEkle(formPanel, "Branş Seçimi", cmbBrans);
        alanEkle(formPanel, "Doktor Seçimi", cmbDoktor);
        alanEkle(formPanel, "Randevu Tarihi", tarihSecici);
        alanEkle(formPanel, "Uygun Saat", cmbSaat);

        // BİLGİLENDİRME
        JLabel altBilgi = new JLabel(
                "Not: Yalnızca uygun olan saatlerden randevu alabilirsiniz."
        );
        altBilgi.setFont(new Font("Arial", Font.PLAIN, 12));
        altBilgi.setForeground(Color.GRAY);
        altBilgi.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(altBilgi);
        formPanel.add(Box.createVerticalStrut(25));

        // RANDEVU OLUŞTUR BUTONU
        JButton btnDevam = new JButton("Randevuyu Oluştur");
        btnDevam.setFont(new Font("Arial", Font.BOLD, 16));
        btnDevam.setForeground(Color.WHITE);
        btnDevam.setBackground(mavi);
        btnDevam.setFocusPainted(false);
        btnDevam.setBorderPainted(false);
        btnDevam.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDevam.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnDevam.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnDevam.setPreferredSize(new Dimension(450, 48));

        formPanel.add(btnDevam);

        sagPanel.add(formPanel, BorderLayout.CENTER);

        anaPanel.add(solPanel, BorderLayout.WEST);
        anaPanel.add(sagPanel, BorderLayout.CENTER);

        add(anaPanel);

        // OLAYLAR
        cmbHastane.addActionListener(e -> doktorlariYukle());

        cmbBrans.addActionListener(e -> doktorlariYukle());

        cmbDoktor.addActionListener(e -> saatleriYukle());

        tarihSecici.addChangeListener(e -> saatleriYukle());

        btnDevam.addActionListener(e -> devamEt());

        // VERİTABANI VERİLERİ
        hastaneleriYukle();
        branslariYukle();
    }

    // COMBOBOX VE TARİH ALANI TASARIMI
    private void alanStili(JComponent alan) {

        alan.setFont(new Font("Arial", Font.PLAIN, 14));
        alan.setPreferredSize(new Dimension(450, 42));
        alan.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        alan.setBackground(Color.WHITE);
        alan.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 232)
                        ),
                        new EmptyBorder(5, 10, 5, 10)
                )
        );
    }

    // FORM ALANI OLUŞTURMA
    private void alanEkle(
            JPanel panel,
            String baslik,
            JComponent alan
    ) {

        JLabel label = new JLabel(baslik);

        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(yaziRengi);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        alan.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
        panel.add(alan);
        panel.add(Box.createVerticalStrut(17));
    }

    // HASTANELERİ GETİR
    private void hastaneleriYukle() {

        List<Secim> liste = dao.hastaneleriGetir();

        cmbHastane.removeAllItems();

        for (Secim secim : liste) {
            cmbHastane.addItem(secim);
        }

        if (liste.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Veritabanında hastane bulunamadı."
            );
        }
    }

    // BRANŞLARI GETİR
    private void branslariYukle() {

        List<Secim> liste = dao.branslariGetir();

        cmbBrans.removeAllItems();

        for (Secim secim : liste) {
            cmbBrans.addItem(secim);
        }
    }

    // DOKTORLARI GETİR
    private void doktorlariYukle() {

        cmbDoktor.removeAllItems();
        cmbSaat.removeAllItems();

        Secim hastane = (Secim) cmbHastane.getSelectedItem();
        Secim brans = (Secim) cmbBrans.getSelectedItem();

        if (hastane == null || brans == null) {
            return;
        }

        List<Secim> liste = dao.doktorlariGetir(
                hastane.getId(),
                brans.getId()
        );

        for (Secim doktor : liste) {
            cmbDoktor.addItem(doktor);
        }

        if (liste.isEmpty()) {
            cmbDoktor.addItem(
                    new Secim(-1, "Doktor bulunamadı")
            );
        }
    }

    // UYGUN SAATLERİ GETİR
    private void saatleriYukle() {

        cmbSaat.removeAllItems();

        Secim doktor = (Secim) cmbDoktor.getSelectedItem();

        if (doktor == null || doktor.getId() == -1) {
            return;
        }

        Date secilenTarih = (Date) tarihSecici.getValue();

        LocalDate tarih = secilenTarih.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        if (!tarih.isAfter(LocalDate.now())) {
            cmbSaat.addItem("İleri bir tarih seçin");
            return;
        }

        List<String> calismaSaatleri =
                dao.calismaSaatleriniGetir(doktor.getId(), tarih);

        List<String> doluSaatler =
                dao.doluSaatleriGetir(doktor.getId(), tarih);

        Set<String> doluSet = new HashSet<>(doluSaatler);

        for (String saat : calismaSaatleri) {

            if (!doluSet.contains(saat)) {
                cmbSaat.addItem(saat);
            }
        }

        if (cmbSaat.getItemCount() == 0) {
            cmbSaat.addItem("Uygun saat bulunamadı");
        }
    }

    // GERÇEK RANDEVU OLUŞTURMA
    private void devamEt() {

        Secim hastane = (Secim) cmbHastane.getSelectedItem();
        Secim brans = (Secim) cmbBrans.getSelectedItem();
        Secim doktor = (Secim) cmbDoktor.getSelectedItem();

        String saat = (String) cmbSaat.getSelectedItem();

        if (hastane == null || brans == null || doktor == null
                || doktor.getId() == -1 || saat == null
                || saat.equals("Uygun saat bulunamadı")
                || saat.equals("İleri bir tarih seçin")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lütfen tüm randevu bilgilerini seçin!",
                    "Eksik Bilgi",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int kullaniciID = Oturum.getKullaniciID();

        if (kullaniciID <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Oturum bulunamadı. Lütfen tekrar giriş yapın!",
                    "Oturum Hatası",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        Date secilenTarih = (Date) tarihSecici.getValue();

        LocalDate tarih = secilenTarih.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        if (!tarih.isAfter(LocalDate.now())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Geçmiş bir tarihe randevu alamazsınız!",
                    "Tarih Hatası",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int onay = JOptionPane.showConfirmDialog(
                this,
                "Hastane: " + hastane +
                        "\nBranş: " + brans +
                        "\nDoktor: " + doktor +
                        "\nTarih: " + tarih +
                        "\nSaat: " + saat +
                        "\n\nRandevunuzu oluşturmak istiyor musunuz?",
                "Randevu Onayı",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (onay != JOptionPane.YES_OPTION) {
            return;
        }

        boolean sonuc = dao.randevuOlustur(
                kullaniciID,
                doktor.getId(),
                tarih,
                saat
        );

        if (sonuc) {

            JOptionPane.showMessageDialog(
                    this,
                    "Randevunuz başarıyla oluşturuldu!",
                    "Başarılı",
                    JOptionPane.INFORMATION_MESSAGE
            );

            saatleriYukle();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Randevu oluşturulamadı!\n" +
                            "Bu saat başka bir hasta tarafından alınmış olabilir.",
                    "Randevu Hatası",
                    JOptionPane.ERROR_MESSAGE
            );

            saatleriYukle();
        }
    }
}
