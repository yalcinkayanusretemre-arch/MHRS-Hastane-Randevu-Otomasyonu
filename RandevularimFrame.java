
package com.mhrs.view;

import com.mhrs.dao.RandevuDAO;
import com.mhrs.utils.Oturum;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

public class RandevularimFrame extends JFrame {

    private JTable tablo;
    private DefaultTableModel model;

    private JLabel lblToplam;
    private JLabel lblBilgi;

    private final RandevuDAO dao = new RandevuDAO();

    private final Color lacivert = new Color(20, 35, 65);
    private final Color mavi = new Color(35, 115, 210);
    private final Color arkaPlan = new Color(245, 247, 250);
    private final Color yazi = new Color(45, 55, 72);

    public RandevularimFrame() {

        setTitle("MHRS - Randevularım");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel anaPanel = new JPanel(new BorderLayout());
        anaPanel.setBackground(arkaPlan);

        // SOL MENÜ
        JPanel solPanel = new JPanel();
        solPanel.setLayout(new BoxLayout(solPanel, BoxLayout.Y_AXIS));
        solPanel.setBackground(lacivert);
        solPanel.setPreferredSize(new Dimension(240, 700));
        solPanel.setBorder(new EmptyBorder(40, 25, 30, 25));

        JLabel logo = new JLabel("MHRS");
        logo.setFont(new Font("Arial", Font.BOLD, 34));
        logo.setForeground(Color.WHITE);

        JLabel altLogo = new JLabel("Hasta Randevu Sistemi");
        altLogo.setFont(new Font("Arial", Font.PLAIN, 12));
        altLogo.setForeground(new Color(190, 205, 225));

        JLabel menuBaslik = new JLabel("HASTA MENÜSÜ");
        menuBaslik.setFont(new Font("Arial", Font.BOLD, 12));
        menuBaslik.setForeground(new Color(150, 170, 200));

        JButton btnAnaSayfa = menuButonu("Ana Sayfa");
        JButton btnRandevu = menuButonu("Randevu Al");
        JButton btnRandevularim = menuButonu("Randevularım");

        btnRandevularim.setBackground(mavi);

        solPanel.add(logo);
        solPanel.add(Box.createVerticalStrut(5));
        solPanel.add(altLogo);
        solPanel.add(Box.createVerticalStrut(60));
        solPanel.add(menuBaslik);
        solPanel.add(Box.createVerticalStrut(20));
        solPanel.add(btnAnaSayfa);
        solPanel.add(Box.createVerticalStrut(10));
        solPanel.add(btnRandevu);
        solPanel.add(Box.createVerticalStrut(10));
        solPanel.add(btnRandevularim);

        // SAĞ PANEL
        JPanel sagPanel = new JPanel(new BorderLayout(20, 20));
        sagPanel.setBackground(arkaPlan);
        sagPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        // ÜST BAŞLIK
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(arkaPlan);

        JPanel baslikPanel = new JPanel();
        baslikPanel.setLayout(new BoxLayout(baslikPanel, BoxLayout.Y_AXIS));
        baslikPanel.setBackground(arkaPlan);

        JLabel baslik = new JLabel("Randevularım");
        baslik.setFont(new Font("Arial", Font.BOLD, 30));
        baslik.setForeground(lacivert);

        JLabel aciklama = new JLabel(
                "Oluşturduğunuz tüm randevuları buradan takip edebilirsiniz."
        );
        aciklama.setFont(new Font("Arial", Font.PLAIN, 14));
        aciklama.setForeground(Color.GRAY);

        baslikPanel.add(baslik);
        baslikPanel.add(Box.createVerticalStrut(7));
        baslikPanel.add(aciklama);

        JButton btnYenile = islemButonu("Yenile", mavi);

        ustPanel.add(baslikPanel, BorderLayout.WEST);
        ustPanel.add(btnYenile, BorderLayout.EAST);

        // İSTATİSTİK KARTI
        JPanel istatistikPanel = new JPanel(new BorderLayout());
        istatistikPanel.setBackground(Color.WHITE);
        istatistikPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(230, 233, 238)
                        ),
                        new EmptyBorder(18, 22, 18, 22)
                )
        );

        JLabel kartBaslik = new JLabel("TOPLAM RANDEVU");
        kartBaslik.setFont(new Font("Arial", Font.BOLD, 12));
        kartBaslik.setForeground(Color.GRAY);

        lblToplam = new JLabel("0");
        lblToplam.setFont(new Font("Arial", Font.BOLD, 30));
        lblToplam.setForeground(mavi);

        JLabel kartAciklama = new JLabel(
                "Hesabınızda kayıtlı randevu sayısı"
        );
        kartAciklama.setFont(new Font("Arial", Font.PLAIN, 12));
        kartAciklama.setForeground(Color.GRAY);

        JPanel kartYazi = new JPanel();
        kartYazi.setLayout(new BoxLayout(kartYazi, BoxLayout.Y_AXIS));
        kartYazi.setBackground(Color.WHITE);

        kartYazi.add(kartBaslik);
        kartYazi.add(Box.createVerticalStrut(8));
        kartYazi.add(lblToplam);
        kartYazi.add(Box.createVerticalStrut(5));
        kartYazi.add(kartAciklama);

        istatistikPanel.add(kartYazi, BorderLayout.CENTER);

        // TABLO
        String[] sutunlar = {
                "Randevu No",
                "Hastane",
                "Branş",
                "Doktor",
                "Tarih",
                "Saat",
                "Durum"
        };

        model = new DefaultTableModel(sutunlar, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablo = new JTable(model);
        tablo.setRowHeight(42);
        tablo.setFont(new Font("Arial", Font.PLAIN, 13));
        tablo.setForeground(yazi);
        tablo.setGridColor(new Color(235, 238, 242));
        tablo.setShowVerticalLines(false);
        tablo.setSelectionBackground(new Color(220, 235, 250));
        tablo.setSelectionForeground(lacivert);
        tablo.setFillsViewportHeight(true);
        tablo.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        tablo.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        tablo.getTableHeader().setBackground(lacivert);
        tablo.getTableHeader().setForeground(Color.WHITE);
        tablo.getTableHeader().setPreferredSize(
                new Dimension(100, 45)
        );
        tablo.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer hucreRenderer =
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column
            ) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column
                );

                setBorder(new EmptyBorder(5, 10, 5, 10));

                if (!isSelected) {
                    c.setBackground(
                            row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(248, 250, 252)
                    );
                }

                if (column == 0 || column == 4
                        || column == 5 || column == 6) {
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                }

                return c;
            }
        };

        for (int i = 0; i < tablo.getColumnCount(); i++) {
            tablo.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(hucreRenderer);
        }

        JScrollPane kaydirma = new JScrollPane(tablo);
        kaydirma.setBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 236)
                )
        );
        kaydirma.getViewport().setBackground(Color.WHITE);

        // TABLO PANELİ
        JPanel tabloPanel = new JPanel(new BorderLayout(0, 12));
        tabloPanel.setBackground(Color.WHITE);
        tabloPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel tabloBaslik = new JLabel("Randevu Listesi");
        tabloBaslik.setFont(new Font("Arial", Font.BOLD, 18));
        tabloBaslik.setForeground(lacivert);

        lblBilgi = new JLabel("Randevularınız yükleniyor...");
        lblBilgi.setFont(new Font("Arial", Font.PLAIN, 12));
        lblBilgi.setForeground(Color.GRAY);

        JPanel tabloUst = new JPanel(new BorderLayout());
        tabloUst.setBackground(Color.WHITE);
        tabloUst.add(tabloBaslik, BorderLayout.WEST);
        tabloUst.add(lblBilgi, BorderLayout.EAST);

        // İŞLEM BUTONLARI
        JPanel butonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        butonPanel.setBackground(Color.WHITE);

        JButton btnIptal = islemButonu(
                "Randevuyu İptal Et", new Color(210, 65, 65)
        );

        JButton btnGuncelle = islemButonu(
                "Tarih / Saat Güncelle", new Color(35, 115, 210)
        );

        butonPanel.add(btnGuncelle);
        butonPanel.add(btnIptal);

        tabloPanel.add(tabloUst, BorderLayout.NORTH);
        tabloPanel.add(kaydirma, BorderLayout.CENTER);
        tabloPanel.add(butonPanel, BorderLayout.SOUTH);

        // ORTA PANEL
        JPanel ortaPanel = new JPanel();
        ortaPanel.setLayout(new BoxLayout(ortaPanel, BoxLayout.Y_AXIS));
        ortaPanel.setBackground(arkaPlan);

        istatistikPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 120)
        );

        ortaPanel.add(istatistikPanel);
        ortaPanel.add(Box.createVerticalStrut(20));
        ortaPanel.add(tabloPanel);

        sagPanel.add(ustPanel, BorderLayout.NORTH);
        sagPanel.add(ortaPanel, BorderLayout.CENTER);

        anaPanel.add(solPanel, BorderLayout.WEST);
        anaPanel.add(sagPanel, BorderLayout.CENTER);

        add(anaPanel);

        // BUTON İŞLEMLERİ
        btnYenile.addActionListener(e -> randevulariYukle());

        btnIptal.addActionListener(e -> randevuIptalEt());

        btnGuncelle.addActionListener(e -> randevuGuncelle());

        btnAnaSayfa.addActionListener(e -> {
            dispose();
            new AnaPanelFrame().setVisible(true);
        });

        btnRandevu.addActionListener(e -> {
            dispose();
            new RandevuFrame().setVisible(true);
        });

        randevulariYukle();
    }

    // MENÜ BUTONU
    private JButton menuButonu(String metin) {

        JButton buton = new JButton(metin);

        buton.setFont(new Font("Arial", Font.BOLD, 14));
        buton.setForeground(Color.WHITE);
        buton.setBackground(lacivert);
        buton.setHorizontalAlignment(SwingConstants.LEFT);
        buton.setFocusPainted(false);
        buton.setBorderPainted(false);
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        buton.setPreferredSize(new Dimension(190, 45));

        return buton;
    }

    // İŞLEM BUTONU
    private JButton islemButonu(String metin, Color renk) {

        JButton buton = new JButton(metin);

        buton.setFont(new Font("Arial", Font.BOLD, 13));
        buton.setForeground(Color.WHITE);
        buton.setBackground(renk);
        buton.setFocusPainted(false);
        buton.setBorderPainted(false);
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buton.setPreferredSize(new Dimension(190, 42));

        return buton;
    }

    // SEÇİLİ RANDEVU NUMARASINI GETİR
    private int seciliRandevuIDGetir() {

        int seciliSatir = tablo.getSelectedRow();

        if (seciliSatir == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lütfen işlem yapmak istediğiniz randevuyu seçin.",
                    "Randevu Seçilmedi",
                    JOptionPane.WARNING_MESSAGE
            );

            return -1;
        }

        int modelSatiri = tablo.convertRowIndexToModel(seciliSatir);

        return Integer.parseInt(
                model.getValueAt(modelSatiri, 0).toString()
        );
    }

    // SEÇİLİ RANDEVUNUN DURUMUNU KONTROL ET
    private boolean randevuIslemeUygunMu(int satir) {

        String durum = model.getValueAt(satir, 6).toString();

        if (!durum.equalsIgnoreCase("BEKLIYOR")
                && !durum.equalsIgnoreCase("ONAYLANDI")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Bu randevu iptal edilemez veya güncellenemez.",
                    "İşlem Yapılamıyor",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        return true;
    }

    // RANDEVU İPTAL
    private void randevuIptalEt() {

        int randevuID = seciliRandevuIDGetir();

        if (randevuID == -1) {
            return;
        }

        int satir = tablo.convertRowIndexToModel(
                tablo.getSelectedRow()
        );

        if (!randevuIslemeUygunMu(satir)) {
            return;
        }

        int cevap = JOptionPane.showConfirmDialog(
                this,
                "Seçtiğiniz randevuyu iptal etmek istiyor musunuz?",
                "Randevu İptali",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (cevap != JOptionPane.YES_OPTION) {
            return;
        }

        boolean sonuc = dao.randevuIptalEt(
                randevuID,
                Oturum.getKullaniciID()
        );

        if (sonuc) {

            JOptionPane.showMessageDialog(
                    this,
                    "Randevunuz başarıyla iptal edildi.",
                    "İşlem Başarılı",
                    JOptionPane.INFORMATION_MESSAGE
            );

            randevulariYukle();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Randevu iptal edilemedi. Lütfen tekrar deneyin.",
                    "İşlem Başarısız",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // RANDEVU TARİH VE SAAT GÜNCELLEME
    private void randevuGuncelle() {

        int randevuID = seciliRandevuIDGetir();

        if (randevuID == -1) {
            return;
        }

        int satir = tablo.convertRowIndexToModel(
                tablo.getSelectedRow()
        );

        if (!randevuIslemeUygunMu(satir)) {
            return;
        }

        int kullaniciID = Oturum.getKullaniciID();

        int doktorID = dao.randevuDoktorIDGetir(
                randevuID,
                kullaniciID
        );

        if (doktorID <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Randevu bilgileri alınamadı.",
                    "Hata",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        LocalDate mevcutTarih = LocalDate.parse(
                model.getValueAt(satir, 4).toString()
        );

        String mevcutSaat = model.getValueAt(satir, 5).toString();

        // Tarih seçici
        Date baslangicTarihi = new Date();

        Date secilenTarih = java.sql.Date.valueOf(mevcutTarih);

        if (secilenTarih.before(baslangicTarihi)) {
            secilenTarih = baslangicTarihi;
        }

        SpinnerDateModel tarihModel = new SpinnerDateModel(
                secilenTarih,
                baslangicTarihi,
                null,
                java.util.Calendar.DAY_OF_MONTH
        );

        JSpinner tarihSpinner = new JSpinner(tarihModel);

        JSpinner.DateEditor tarihEditor =
                new JSpinner.DateEditor(
                        tarihSpinner,
                        "dd.MM.yyyy"
                );

        tarihSpinner.setEditor(tarihEditor);

        // Saat seçici
        JComboBox<String> saatCombo = new JComboBox<>();

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 8));

        panel.add(new JLabel("Yeni Randevu Tarihi:"));
        panel.add(tarihSpinner);

        panel.add(new JLabel("Yeni Randevu Saati:"));
        panel.add(saatCombo);

        Runnable saatleriYukle = () -> {

            saatCombo.removeAllItems();

            Date tarih = (Date) tarihSpinner.getValue();

            LocalDate yeniTarih = new java.sql.Date(
                    tarih.getTime()
            ).toLocalDate();

            List<String> saatler =
                    dao.calismaSaatleriniGetir(doktorID, yeniTarih);

            List<String> doluSaatler =
                    dao.doluSaatleriGetir(doktorID, yeniTarih);

            // Güncellenen randevunun mevcut saatini boş kabul et
            if (yeniTarih.equals(mevcutTarih)) {
                doluSaatler.removeIf(
                        saat -> saat.startsWith(mevcutSaat.substring(0, 5))
                );
            }

            for (String saat : saatler) {

                if (!doluSaatler.contains(saat)) {

                    // Geçmiş saatleri gösterme
                    if (yeniTarih.isEqual(LocalDate.now())
                            && !LocalTime.parse(saat).isAfter(
                                    LocalTime.now())) {
                        continue;
                    }

                    saatCombo.addItem(saat);
                }
            }

            if (saatCombo.getItemCount() == 0) {
                saatCombo.addItem("Müsait saat bulunamadı");
            }
        };

        tarihSpinner.addChangeListener(e -> saatleriYukle.run());

        saatleriYukle.run();

        int cevap = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Randevu Tarihi ve Saati Güncelle",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (cevap != JOptionPane.OK_OPTION) {
            return;
        }

        String yeniSaat = (String) saatCombo.getSelectedItem();

        if (yeniSaat == null
                || yeniSaat.equals("Müsait saat bulunamadı")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seçilen tarihte müsait saat bulunmuyor.",
                    "Uygun Saat Yok",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Date tarih = (Date) tarihSpinner.getValue();

        LocalDate yeniTarih = new java.sql.Date(
                tarih.getTime()
        ).toLocalDate();

        boolean sonuc = dao.randevuGuncelle(
                randevuID,
                kullaniciID,
                doktorID,
                yeniTarih,
                yeniSaat
        );

        if (sonuc) {

            JOptionPane.showMessageDialog(
                    this,
                    "Randevunuz başarıyla güncellendi.",
                    "İşlem Başarılı",
                    JOptionPane.INFORMATION_MESSAGE
            );

            randevulariYukle();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Randevu güncellenemedi. Seçilen saat dolmuş "
                            + "veya doktor o gün çalışmıyor olabilir.",
                    "Güncelleme Başarısız",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // RANDEVULARI VERİTABANINDAN GETİR
    private void randevulariYukle() {

        model.setRowCount(0);

        int kullaniciID = Oturum.getKullaniciID();

        if (kullaniciID <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Oturum bulunamadı. Lütfen tekrar giriş yapın.",
                    "Oturum Hatası",
                    JOptionPane.ERROR_MESSAGE
            );

            dispose();
            return;
        }

        List<String[]> randevular =
                dao.randevularimiGetir(kullaniciID);

        for (String[] randevu : randevular) {
            model.addRow(randevu);
        }

        lblToplam.setText(String.valueOf(randevular.size()));

        if (randevular.isEmpty()) {
            lblBilgi.setText("Henüz randevunuz bulunmuyor.");
        } else {
            lblBilgi.setText(
                    randevular.size() + " randevu listeleniyor"
            );
        }
    }
}
