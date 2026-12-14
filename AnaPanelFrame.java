
package com.mhrs.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.mhrs.utils.Oturum;
import com.mhrs.dao.KullaniciDAO;
import com.mhrs.dao.RandevuDAO;

public class AnaPanelFrame extends JFrame {

    // RENKLER
    private final Color lacivert = new Color(19, 35, 65);
    private final Color mavi = new Color(43, 116, 210);
    private final Color acikMavi = new Color(231, 241, 255);
    private final Color arkaPlan = new Color(244, 247, 252);
    private final Color yazi = new Color(39, 51, 73);
    private final Color gri = new Color(120, 132, 150);
    private final Color yesil = new Color(35, 160, 115);
    private final Color turuncu = new Color(230, 150, 55);
    private final Color kirmizi = new Color(220, 85, 85);

    // KULLANICI VE RANDEVU
    private String adSoyad = "Hasta";
    private int kullaniciID;

    private final RandevuDAO randevuDAO = new RandevuDAO();

    private List<String[]> randevular = new ArrayList<>();

    // TAKVİM
    private YearMonth goruntulenenAy = YearMonth.now();
    private LocalDate secilenTarih = LocalDate.now();

    private JPanel takvimGrid;
    private JPanel detayPanel;
    private JPanel yaklasanPanel;

    private JLabel ayBaslik;
    private JLabel secilenGunBaslik;

    private JLabel toplamRandevuLabel;
    private JLabel bekleyenRandevuLabel;
    private JLabel onaylananRandevuLabel;

    private final DateTimeFormatter tarihFormat =
            DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final Locale turkce = Locale.forLanguageTag("tr-TR");

    public AnaPanelFrame() {

        setTitle("MHRS | Hasta Yönetim Sistemi");
        setSize(1450, 900);
        setMinimumSize(new Dimension(1150, 750));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        kullaniciID = Oturum.getKullaniciID();

        kullaniciBilgileriniGetir();
        randevulariGetir();

        JPanel anaPanel = new JPanel(new BorderLayout());
        anaPanel.setBackground(arkaPlan);

        anaPanel.add(solMenuOlustur(), BorderLayout.WEST);
        anaPanel.add(anaIcerikOlustur(), BorderLayout.CENTER);

        setContentPane(anaPanel);

        takvimiGuncelle();
        gunDetaylariniGoster(secilenTarih);
        yaklasanRandevulariGoster();
        istatistikleriGuncelle();
    }

    // -------------------------------------------------
    // KULLANICI BİLGİLERİ
    // -------------------------------------------------

    private void kullaniciBilgileriniGetir() {

        if (kullaniciID <= 0) {
            return;
        }

        String[] bilgiler =
                new KullaniciDAO().kullaniciBilgileriniGetir(kullaniciID);

        if (bilgiler != null && bilgiler.length >= 2) {
            adSoyad = bilgiler[0] + " " + bilgiler[1];
        }
    }

    // -------------------------------------------------
    // RANDEVULARI VERİTABANINDAN GETİR
    // -------------------------------------------------

    private void randevulariGetir() {

        if (kullaniciID > 0) {
            List<String[]> gelen =
                    randevuDAO.randevularimiGetir(kullaniciID);

            if (gelen != null) {
                randevular = gelen;
            }
        }
    }

    // -------------------------------------------------
    // SOL MENÜ
    // -------------------------------------------------

    private JPanel solMenuOlustur() {

        JPanel menu = new JPanel();
        menu.setPreferredSize(new Dimension(250, 900));
        menu.setBackground(lacivert);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(new EmptyBorder(32, 20, 25, 20));

        JLabel logo = new JLabel("MHRS");
        logo.setFont(new Font("Arial", Font.BOLD, 38));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logoAlt = new JLabel("HASTA YÖNETİM SİSTEMİ");
        logoAlt.setFont(new Font("Arial", Font.BOLD, 10));
        logoAlt.setForeground(new Color(160, 180, 210));
        logoAlt.setAlignmentX(Component.LEFT_ALIGNMENT);

        menu.add(logo);
        menu.add(Box.createVerticalStrut(5));
        menu.add(logoAlt);
        menu.add(Box.createVerticalStrut(55));

        JLabel menuBaslik = new JLabel("ANA MENÜ");
        menuBaslik.setFont(new Font("Arial", Font.BOLD, 11));
        menuBaslik.setForeground(new Color(145, 160, 185));
        menuBaslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        menu.add(menuBaslik);
        menu.add(Box.createVerticalStrut(17));

        JButton btnAnaSayfa = menuButonu("⌂    Ana Sayfa", true);
        JButton btnRandevuAl = menuButonu("+    Randevu Al", false);
        JButton btnRandevularim = menuButonu("▣    Randevularım", false);
        JButton btnProfil = menuButonu("●    Profilim", false);

        menu.add(btnAnaSayfa);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btnRandevuAl);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btnRandevularim);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btnProfil);

        menu.add(Box.createVerticalGlue());

        JPanel yardimPanel = new JPanel();
        yardimPanel.setLayout(new BoxLayout(yardimPanel, BoxLayout.Y_AXIS));
        yardimPanel.setBackground(new Color(30, 50, 85));
        yardimPanel.setBorder(new EmptyBorder(17, 15, 17, 15));
        yardimPanel.setMaximumSize(new Dimension(220, 105));

        JLabel yardimBaslik = new JLabel("Sağlığınız önemli!");
        yardimBaslik.setForeground(Color.WHITE);
        yardimBaslik.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel yardimYazi = new JLabel(
                "<html><body style='width:165px'>"
                        + "Randevularınızı düzenli takip etmeyi unutmayın."
                        + "</body></html>"
        );
        yardimYazi.setForeground(new Color(190, 205, 225));
        yardimYazi.setFont(new Font("Arial", Font.PLAIN, 11));

        yardimPanel.add(yardimBaslik);
        yardimPanel.add(Box.createVerticalStrut(8));
        yardimPanel.add(yardimYazi);

        menu.add(yardimPanel);
        menu.add(Box.createVerticalStrut(20));

        JLabel altBilgi = new JLabel("MHRS Hasta Portalı");
        altBilgi.setForeground(new Color(160, 180, 210));
        altBilgi.setFont(new Font("Arial", Font.PLAIN, 12));
        altBilgi.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnCikis = menuButonu("↪    Güvenli Çıkış", false);

        menu.add(altBilgi);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btnCikis);

        // MENÜ İŞLEMLERİ

        btnAnaSayfa.addActionListener(e -> {
            randevulariGetir();
            anaSayfayiYenile();
        });

        btnRandevuAl.addActionListener(e ->
                new RandevuFrame().setVisible(true)
        );

        btnRandevularim.addActionListener(e ->
                new RandevularimFrame().setVisible(true)
        );

        btnProfil.addActionListener(e ->
                new ProfilFrame().setVisible(true)
        );

        btnCikis.addActionListener(e -> {

            int cevap = JOptionPane.showConfirmDialog(
                    this,
                    "Çıkış yapmak istediğinize emin misiniz?",
                    "Güvenli Çıkış",
                    JOptionPane.YES_NO_OPTION
            );

            if (cevap == JOptionPane.YES_OPTION) {
                Oturum.oturumuKapat();
                dispose();
                new LoginFrame().setVisible(true);
            }
        });

        return menu;
    }

    // -------------------------------------------------
    // ANA İÇERİK
    // -------------------------------------------------

    private JPanel anaIcerikOlustur() {

        JPanel icerik = new JPanel(new BorderLayout());
        icerik.setBackground(arkaPlan);
        icerik.setBorder(new EmptyBorder(27, 30, 25, 30));

        JPanel ustPanel = ustPanelOlustur();

        JPanel govde = new JPanel();
        govde.setOpaque(false);
        govde.setLayout(new BoxLayout(govde, BoxLayout.Y_AXIS));

        govde.add(karsilamaKarti());
        govde.add(Box.createVerticalStrut(22));

        govde.add(istatistikPaneli());
        govde.add(Box.createVerticalStrut(25));

        govde.add(takvimVeRandevularPaneli());
        govde.add(Box.createVerticalStrut(20));

        govde.add(bilgilendirmePaneli());

        JScrollPane scroll = new JScrollPane(govde);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        icerik.add(ustPanel, BorderLayout.NORTH);
        icerik.add(scroll, BorderLayout.CENTER);

        return icerik;
    }

    // -------------------------------------------------
    // ÜST BAŞLIK
    // -------------------------------------------------

    private JPanel ustPanelOlustur() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(0, 0, 23, 0));

        JPanel sol = new JPanel();
        sol.setOpaque(false);
        sol.setLayout(new BoxLayout(sol, BoxLayout.Y_AXIS));

        JLabel baslik = new JLabel("Hasta Paneli");
        baslik.setFont(new Font("Arial", Font.BOLD, 27));
        baslik.setForeground(yazi);

        JLabel alt = new JLabel(
                "Sağlık işlemlerinizi tek bir yerden yönetin."
        );
        alt.setFont(new Font("Arial", Font.PLAIN, 13));
        alt.setForeground(gri);

        sol.add(baslik);
        sol.add(Box.createVerticalStrut(5));
        sol.add(alt);

        JPanel kullanici = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        kullanici.setOpaque(false);

        JLabel ikon = new JLabel("●");
        ikon.setFont(new Font("Arial", Font.BOLD, 22));
        ikon.setForeground(mavi);

        JLabel isim = new JLabel(adSoyad);
        isim.setFont(new Font("Arial", Font.BOLD, 14));
        isim.setForeground(yazi);

        kullanici.add(ikon);
        kullanici.add(isim);

        panel.add(sol, BorderLayout.WEST);
        panel.add(kullanici, BorderLayout.EAST);

        return panel;
    }

    // -------------------------------------------------
    // KARŞILAMA KARTI
    // -------------------------------------------------

    private JPanel karsilamaKarti() {

        JPanel kart = new JPanel(new BorderLayout());
        kart.setBackground(mavi);
        kart.setBorder(new EmptyBorder(25, 28, 25, 28));
        kart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 135));

        JPanel metin = new JPanel();
        metin.setOpaque(false);
        metin.setLayout(new BoxLayout(metin, BoxLayout.Y_AXIS));

        JLabel hosgeldin = new JLabel("Hoş Geldiniz, " + adSoyad + "!");
        hosgeldin.setFont(new Font("Arial", Font.BOLD, 25));
        hosgeldin.setForeground(Color.WHITE);

        JLabel aciklama = new JLabel(
                "Sağlık randevularınızı buradan kolayca takip edebilirsiniz."
        );
        aciklama.setFont(new Font("Arial", Font.PLAIN, 13));
        aciklama.setForeground(new Color(225, 238, 255));

        metin.add(hosgeldin);
        metin.add(Box.createVerticalStrut(10));
        metin.add(aciklama);

        JLabel kalp = new JLabel("♥");
        kalp.setFont(new Font("Arial", Font.BOLD, 53));
        kalp.setForeground(Color.WHITE);

        kart.add(metin, BorderLayout.WEST);
        kart.add(kalp, BorderLayout.EAST);

        return kart;
    }

    // -------------------------------------------------
    // İSTATİSTİK KARTLARI
    // -------------------------------------------------

    private JPanel istatistikPaneli() {

        JPanel ana = new JPanel();
        ana.setOpaque(false);
        ana.setLayout(new BoxLayout(ana, BoxLayout.Y_AXIS));

        JLabel baslik = bolumBasligi("Genel Bakış");
        baslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        ana.add(baslik);
        ana.add(Box.createVerticalStrut(13));

        JPanel kartlar = new JPanel(new GridLayout(1, 3, 15, 0));
        kartlar.setOpaque(false);
        kartlar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));

        toplamRandevuLabel = new JLabel("0");
        bekleyenRandevuLabel = new JLabel("0");
        onaylananRandevuLabel = new JLabel("0");

        kartlar.add(istatistikKarti(
                "Toplam Randevu",
                toplamRandevuLabel,
                "▣",
                mavi
        ));

        kartlar.add(istatistikKarti(
                "Bekleyen Randevu",
                bekleyenRandevuLabel,
                "◷",
                turuncu
        ));

        kartlar.add(istatistikKarti(
                "Onaylanan Randevu",
                onaylananRandevuLabel,
                "✓",
                yesil
        ));

        ana.add(kartlar);

        return ana;
    }

    private JPanel istatistikKarti(
            String baslik,
            JLabel sayi,
            String ikon,
            Color renk) {

        JPanel kart = new JPanel(new BorderLayout(12, 0));
        kart.setBackground(Color.WHITE);
        kart.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(232, 237, 245)),
                        new EmptyBorder(15, 17, 15, 17)
                )
        );

        JPanel ikonPanel = new JPanel(new GridBagLayout());
        ikonPanel.setPreferredSize(new Dimension(48, 48));
        ikonPanel.setBackground(new Color(
                renk.getRed(),
                renk.getGreen(),
                renk.getBlue(),
                25
        ));

        JLabel ikonLabel = new JLabel(ikon);
        ikonLabel.setFont(new Font("Arial", Font.BOLD, 25));
        ikonLabel.setForeground(renk);

        ikonPanel.add(ikonLabel);

        JPanel metin = new JPanel();
        metin.setOpaque(false);
        metin.setLayout(new BoxLayout(metin, BoxLayout.Y_AXIS));

        JLabel baslikLabel = new JLabel(baslik);
        baslikLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        baslikLabel.setForeground(gri);

        sayi.setFont(new Font("Arial", Font.BOLD, 25));
        sayi.setForeground(yazi);

        metin.add(baslikLabel);
        metin.add(Box.createVerticalStrut(5));
        metin.add(sayi);

        kart.add(ikonPanel, BorderLayout.WEST);
        kart.add(metin, BorderLayout.CENTER);

        return kart;
    }

    // -------------------------------------------------
    // TAKVİM VE YAKLAŞAN RANDEVULAR
    // -------------------------------------------------

    private JPanel takvimVeRandevularPaneli() {

        JPanel ana = new JPanel(new BorderLayout(18, 0));
        ana.setOpaque(false);
        ana.setPreferredSize(new Dimension(1000, 560));
        ana.setMaximumSize(new Dimension(Integer.MAX_VALUE, 560));

        JPanel sol = new JPanel(new BorderLayout(0, 15));
        sol.setOpaque(false);

        sol.add(takvimPaneli(), BorderLayout.NORTH);

        detayPanel = new JPanel();
        detayPanel.setBackground(Color.WHITE);
        detayPanel.setLayout(new BoxLayout(detayPanel, BoxLayout.Y_AXIS));
        detayPanel.setBorder(new EmptyBorder(17, 20, 17, 20));

        sol.add(detayPanel, BorderLayout.CENTER);

        yaklasanPanel = new JPanel();
        yaklasanPanel.setBackground(Color.WHITE);
        yaklasanPanel.setLayout(new BoxLayout(yaklasanPanel, BoxLayout.Y_AXIS));
        yaklasanPanel.setBorder(new EmptyBorder(20, 18, 20, 18));
        yaklasanPanel.setPreferredSize(new Dimension(295, 500));

        ana.add(sol, BorderLayout.CENTER);
        ana.add(yaklasanPanel, BorderLayout.EAST);

        return ana;
    }

    // -------------------------------------------------
    // TAKVİM PANELİ
    // -------------------------------------------------

    private JPanel takvimPaneli() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(232, 237, 245)),
                        new EmptyBorder(18, 20, 18, 20)
                )
        );

        JPanel ust = new JPanel(new BorderLayout());
        ust.setOpaque(false);

        JLabel baslik = new JLabel("Randevu Takvimi");
        baslik.setFont(new Font("Arial", Font.BOLD, 18));
        baslik.setForeground(yazi);

        JPanel ayKontrol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 0));
        ayKontrol.setOpaque(false);

        JButton onceki = ayButonu("‹");
        JButton sonraki = ayButonu("›");

        ayBaslik = new JLabel();
        ayBaslik.setFont(new Font("Arial", Font.BOLD, 14));
        ayBaslik.setForeground(yazi);
        ayBaslik.setPreferredSize(new Dimension(135, 30));
        ayBaslik.setHorizontalAlignment(SwingConstants.CENTER);

        onceki.addActionListener(e -> {
            goruntulenenAy = goruntulenenAy.minusMonths(1);
            takvimiGuncelle();
        });

        sonraki.addActionListener(e -> {
            goruntulenenAy = goruntulenenAy.plusMonths(1);
            takvimiGuncelle();
        });

        ayKontrol.add(onceki);
        ayKontrol.add(ayBaslik);
        ayKontrol.add(sonraki);

        ust.add(baslik, BorderLayout.WEST);
        ust.add(ayKontrol, BorderLayout.EAST);

        panel.add(ust, BorderLayout.NORTH);

        takvimGrid = new JPanel(new GridLayout(0, 7, 5, 5));
        takvimGrid.setOpaque(false);

        panel.add(takvimGrid, BorderLayout.CENTER);

        return panel;
    }

    private JButton ayButonu(String metin) {

        JButton buton = new JButton(metin);
        buton.setFont(new Font("Arial", Font.BOLD, 21));
        buton.setForeground(mavi);
        buton.setBackground(acikMavi);
        buton.setPreferredSize(new Dimension(35, 32));
        buton.setBorderPainted(false);
        buton.setFocusPainted(false);
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return buton;
    }

    // -------------------------------------------------
    // TAKVİMİ OLUŞTUR
    // -------------------------------------------------

    private void takvimiGuncelle() {

        if (takvimGrid == null || ayBaslik == null) {
            return;
        }

        takvimGrid.removeAll();

        String ayAdi = goruntulenenAy.getMonth()
                .getDisplayName(TextStyle.FULL, turkce);

        ayBaslik.setText(
                ayAdi.substring(0, 1).toUpperCase(turkce)
                        + ayAdi.substring(1)
                        + " " + goruntulenenAy.getYear()
        );

        String[] gunler = {
                "Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz"
        };

        for (String gun : gunler) {

            JLabel etiket = new JLabel(gun, SwingConstants.CENTER);
            etiket.setFont(new Font("Arial", Font.BOLD, 12));
            etiket.setForeground(gri);

            takvimGrid.add(etiket);
        }

        LocalDate ilkGun = goruntulenenAy.atDay(1);

        int bosluk = ilkGun.getDayOfWeek().getValue() - 1;

        for (int i = 0; i < bosluk; i++) {
            takvimGrid.add(new JLabel(""));
        }

        int gunSayisi = goruntulenenAy.lengthOfMonth();

        for (int gun = 1; gun <= gunSayisi; gun++) {

            LocalDate tarih = goruntulenenAy.atDay(gun);

            int randevuSayisi = oGunRandevuSayisi(tarih);

            JButton gunButonu = new JButton();

            String metin = "<html><center>"
                    + "<b>" + gun + "</b>";

            if (randevuSayisi > 0) {
                metin += "<br><font color='#FFFFFF'>● "
                        + randevuSayisi + "</font>";
            } else {
                metin += "<br>&nbsp;";
            }

            metin += "</center></html>";

            gunButonu.setText(metin);
            gunButonu.setFont(new Font("Arial", Font.PLAIN, 12));
            gunButonu.setFocusPainted(false);
            gunButonu.setBorder(
                    BorderFactory.createLineBorder(
                            new Color(237, 240, 245)
                    )
            );
            gunButonu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            if (tarih.equals(secilenTarih)) {
                gunButonu.setBackground(mavi);
                gunButonu.setForeground(Color.WHITE);
            } else if (tarih.equals(LocalDate.now())) {
                gunButonu.setBackground(acikMavi);
                gunButonu.setForeground(mavi);
            } else if (randevuSayisi > 0) {
                gunButonu.setBackground(new Color(91, 145, 215));
                gunButonu.setForeground(Color.WHITE);
            } else {
                gunButonu.setBackground(Color.WHITE);
                gunButonu.setForeground(yazi);
            }

            gunButonu.addActionListener(e -> {
                secilenTarih = tarih;
                takvimiGuncelle();
                gunDetaylariniGoster(tarih);
            });

            takvimGrid.add(gunButonu);
        }

        takvimGrid.revalidate();
        takvimGrid.repaint();
    }

    // -------------------------------------------------
    // SEÇİLEN GÜNÜN RANDEVULARI
    // -------------------------------------------------

    private void gunDetaylariniGoster(LocalDate tarih) {

        if (detayPanel == null) {
            return;
        }

        detayPanel.removeAll();

        String tarihYazi = tarih.format(tarihFormat);

        secilenGunBaslik = new JLabel(
                tarihYazi + " - Randevu Detayları"
        );

        secilenGunBaslik.setFont(
                new Font("Arial", Font.BOLD, 16)
        );
        secilenGunBaslik.setForeground(yazi);
        secilenGunBaslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        detayPanel.add(secilenGunBaslik);
        detayPanel.add(Box.createVerticalStrut(12));

        boolean bulundu = false;

        for (String[] r : randevular) {

            if (r.length < 7 || !randevuTarihi(r).equals(tarih)) {
                continue;
            }

            if ("IPTAL".equalsIgnoreCase(r[6])) {
                continue;
            }

            bulundu = true;

            detayPanel.add(randevuDetayKarti(r));
            detayPanel.add(Box.createVerticalStrut(8));
        }

        if (!bulundu) {

            JLabel bos = new JLabel(
                    "Bu tarihte kayıtlı randevunuz bulunmuyor."
            );

            bos.setFont(new Font("Arial", Font.PLAIN, 13));
            bos.setForeground(gri);
            bos.setAlignmentX(Component.LEFT_ALIGNMENT);

            detayPanel.add(bos);
        }

        detayPanel.revalidate();
        detayPanel.repaint();
    }

    private JPanel randevuDetayKarti(String[] r) {

        JPanel kart = new JPanel(new BorderLayout(12, 5));
        kart.setBackground(new Color(246, 249, 253));
        kart.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(231, 237, 245)),
                        new EmptyBorder(11, 13, 11, 13)
                )
        );

        JLabel saat = new JLabel(saatDuzenle(r[5]));
        saat.setFont(new Font("Arial", Font.BOLD, 17));
        saat.setForeground(mavi);
        saat.setPreferredSize(new Dimension(65, 35));

        JPanel bilgi = new JPanel();
        bilgi.setOpaque(false);
        bilgi.setLayout(new BoxLayout(bilgi, BoxLayout.Y_AXIS));

        JLabel doktor = new JLabel(r[3]);
        doktor.setFont(new Font("Arial", Font.BOLD, 13));
        doktor.setForeground(yazi);

        JLabel hastane = new JLabel(r[1] + " - " + r[2]);
        hastane.setFont(new Font("Arial", Font.PLAIN, 11));
        hastane.setForeground(gri);

        JLabel durum = durumEtiketi(r[6]);

        bilgi.add(doktor);
        bilgi.add(Box.createVerticalStrut(5));
        bilgi.add(hastane);
        bilgi.add(Box.createVerticalStrut(6));
        bilgi.add(durum);

        kart.add(saat, BorderLayout.WEST);
        kart.add(bilgi, BorderLayout.CENTER);

        kart.setAlignmentX(Component.LEFT_ALIGNMENT);
        kart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        return kart;
    }

    // -------------------------------------------------
    // YAKLAŞAN RANDEVULAR
    // -------------------------------------------------

    private void yaklasanRandevulariGoster() {

        if (yaklasanPanel == null) {
            return;
        }

        yaklasanPanel.removeAll();

        JLabel baslik = new JLabel("Yaklaşan Randevular");
        baslik.setFont(new Font("Arial", Font.BOLD, 17));
        baslik.setForeground(yazi);
        baslik.setAlignmentX(Component.LEFT_ALIGNMENT);

        yaklasanPanel.add(baslik);
        yaklasanPanel.add(Box.createVerticalStrut(7));

        JLabel alt = new JLabel("En yakın randevularınız");
        alt.setFont(new Font("Arial", Font.PLAIN, 11));
        alt.setForeground(gri);
        alt.setAlignmentX(Component.LEFT_ALIGNMENT);

        yaklasanPanel.add(alt);
        yaklasanPanel.add(Box.createVerticalStrut(17));

        List<String[]> gelecek = new ArrayList<>();

        for (String[] r : randevular) {

            if (r.length < 7) {
                continue;
            }

            LocalDate tarih = randevuTarihi(r);

            if (tarih == null || tarih.isBefore(LocalDate.now())) {
                continue;
            }

            if ("IPTAL".equalsIgnoreCase(r[6])
                    || "TAMAMLANDI".equalsIgnoreCase(r[6])) {
                continue;
            }

            gelecek.add(r);
        }

        gelecek.sort((a, b) -> {

            LocalDate tarihA = randevuTarihi(a);
            LocalDate tarihB = randevuTarihi(b);

            int sonuc = tarihA.compareTo(tarihB);

            if (sonuc == 0) {
                return a[5].compareTo(b[5]);
            }

            return sonuc;
        });

        if (gelecek.isEmpty()) {

            JLabel bos = new JLabel(
                    "<html><body style='width:220px'>"
                            + "Yaklaşan bir randevunuz bulunmuyor."
                            + "</body></html>"
            );

            bos.setFont(new Font("Arial", Font.PLAIN, 12));
            bos.setForeground(gri);
            bos.setAlignmentX(Component.LEFT_ALIGNMENT);

            yaklasanPanel.add(bos);

        } else {

            int limit = Math.min(gelecek.size(), 8);

            for (int i = 0; i < limit; i++) {

                yaklasanPanel.add(yaklasanRandevuKarti(gelecek.get(i)));
                yaklasanPanel.add(Box.createVerticalStrut(12));
            }
        }

        JButton tumunuGor = new JButton("Tüm Randevularımı Gör");
        tumunuGor.setFont(new Font("Arial", Font.BOLD, 12));
        tumunuGor.setForeground(mavi);
        tumunuGor.setBackground(acikMavi);
        tumunuGor.setBorder(new EmptyBorder(11, 8, 11, 8));
        tumunuGor.setFocusPainted(false);
        tumunuGor.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tumunuGor.setAlignmentX(Component.LEFT_ALIGNMENT);

        tumunuGor.addActionListener(e ->
                new RandevularimFrame().setVisible(true)
        );

        yaklasanPanel.add(Box.createVerticalGlue());
        yaklasanPanel.add(tumunuGor);

        yaklasanPanel.revalidate();
        yaklasanPanel.repaint();
    }

    private JPanel yaklasanRandevuKarti(String[] r) {

        JPanel kart = new JPanel();
        kart.setLayout(new BoxLayout(kart, BoxLayout.Y_AXIS));
        kart.setBackground(new Color(247, 249, 253));
        kart.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(232, 237, 245)),
                        new EmptyBorder(12, 12, 12, 12)
                )
        );

        JLabel tarih = new JLabel(
                randevuTarihi(r).format(tarihFormat)
                        + "  •  " + saatDuzenle(r[5])
        );

        tarih.setFont(new Font("Arial", Font.BOLD, 12));
        tarih.setForeground(mavi);

        JLabel doktor = new JLabel(r[3]);
        doktor.setFont(new Font("Arial", Font.BOLD, 12));
        doktor.setForeground(yazi);

        JLabel brans = new JLabel(r[2]);
        brans.setFont(new Font("Arial", Font.PLAIN, 11));
        brans.setForeground(gri);

        kart.add(tarih);
        kart.add(Box.createVerticalStrut(7));
        kart.add(doktor);
        kart.add(Box.createVerticalStrut(4));
        kart.add(brans);
        kart.add(Box.createVerticalStrut(7));
        kart.add(durumEtiketi(r[6]));

        kart.setAlignmentX(Component.LEFT_ALIGNMENT);
        kart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        return kart;
    }

    // -------------------------------------------------
    // İSTATİSTİKLERİ HESAPLA
    // -------------------------------------------------

    private void istatistikleriGuncelle() {

        int toplam = 0;
        int bekleyen = 0;
        int onaylanan = 0;

        for (String[] r : randevular) {

            if (r.length < 7) {
                continue;
            }

            String durum = r[6];

            if ("IPTAL".equalsIgnoreCase(durum)) {
                continue;
            }

            toplam++;

            if ("BEKLIYOR".equalsIgnoreCase(durum)) {
                bekleyen++;
            }

            if ("ONAYLANDI".equalsIgnoreCase(durum)) {
                onaylanan++;
            }
        }

        toplamRandevuLabel.setText(String.valueOf(toplam));
        bekleyenRandevuLabel.setText(String.valueOf(bekleyen));
        onaylananRandevuLabel.setText(String.valueOf(onaylanan));
    }

    // -------------------------------------------------
    // BİLGİLENDİRME
    // -------------------------------------------------

    private JPanel bilgilendirmePaneli() {

        JPanel panel = new JPanel(new BorderLayout(12, 0));
        panel.setBackground(Color.WHITE);
        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(232, 237, 245)),
                        new EmptyBorder(17, 20, 17, 20)
                )
        );

        JLabel ikon = new JLabel("ⓘ");
        ikon.setFont(new Font("Arial", Font.BOLD, 27));
        ikon.setForeground(mavi);

        JPanel metin = new JPanel();
        metin.setOpaque(false);
        metin.setLayout(new BoxLayout(metin, BoxLayout.Y_AXIS));

        JLabel baslik = new JLabel("Önemli Bilgilendirme");
        baslik.setFont(new Font("Arial", Font.BOLD, 14));
        baslik.setForeground(yazi);

        JLabel aciklama = new JLabel(
                "Randevu saatinizden önce hastanede bulunmayı unutmayın."
        );
        aciklama.setFont(new Font("Arial", Font.PLAIN, 12));
        aciklama.setForeground(gri);

        metin.add(baslik);
        metin.add(Box.createVerticalStrut(5));
        metin.add(aciklama);

        panel.add(ikon, BorderLayout.WEST);
        panel.add(metin, BorderLayout.CENTER);

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 85));

        return panel;
    }

    // -------------------------------------------------
    // YARDIMCI METOTLAR
    // -------------------------------------------------

    private JLabel bolumBasligi(String metin) {

        JLabel etiket = new JLabel(metin);
        etiket.setFont(new Font("Arial", Font.BOLD, 18));
        etiket.setForeground(yazi);

        return etiket;
    }

    private JButton menuButonu(String metin, boolean aktif) {

        JButton buton = new JButton(metin);

        buton.setMaximumSize(new Dimension(215, 46));
        buton.setPreferredSize(new Dimension(215, 46));
        buton.setFont(new Font("Arial", Font.BOLD, 13));
        buton.setForeground(Color.WHITE);
        buton.setBackground(aktif ? mavi : lacivert);
        buton.setBorder(new EmptyBorder(0, 14, 0, 10));
        buton.setFocusPainted(false);
        buton.setBorderPainted(false);
        buton.setHorizontalAlignment(SwingConstants.LEFT);
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return buton;
    }

    private JLabel durumEtiketi(String durum) {

        JLabel etiket = new JLabel(durum);

        etiket.setFont(new Font("Arial", Font.BOLD, 10));
        etiket.setOpaque(true);
        etiket.setBorder(new EmptyBorder(4, 8, 4, 8));

        if ("ONAYLANDI".equalsIgnoreCase(durum)) {
            etiket.setForeground(new Color(25, 125, 90));
            etiket.setBackground(new Color(225, 246, 237));
        } else if ("BEKLIYOR".equalsIgnoreCase(durum)) {
            etiket.setForeground(new Color(175, 110, 20));
            etiket.setBackground(new Color(255, 243, 220));
        } else if ("IPTAL".equalsIgnoreCase(durum)) {
            etiket.setForeground(new Color(185, 55, 55));
            etiket.setBackground(new Color(255, 230, 230));
        } else {
            etiket.setForeground(gri);
            etiket.setBackground(new Color(238, 241, 246));
        }

        return etiket;
    }

    private int oGunRandevuSayisi(LocalDate tarih) {

        int sayi = 0;

        for (String[] r : randevular) {

            if (r.length < 7) {
                continue;
            }

            if (tarih.equals(randevuTarihi(r))
                    && !"IPTAL".equalsIgnoreCase(r[6])) {
                sayi++;
            }
        }

        return sayi;
    }

    private LocalDate randevuTarihi(String[] r) {

        try {
            if (r == null || r.length < 5 || r[4] == null) {
                return null;
            }

            String tarih = r[4].trim();

            if (tarih.length() >= 10) {
                tarih = tarih.substring(0, 10);
            }

            return LocalDate.parse(tarih);

        } catch (Exception e) {
            return null;
        }
    }

    private String saatDuzenle(String saat) {

        if (saat == null) {
            return "";
        }

        saat = saat.trim();

        if (saat.length() >= 5) {
            return saat.substring(0, 5);
        }

        return saat;
    }

    // -------------------------------------------------
    // ANA SAYFAYI YENİLE
    // -------------------------------------------------

    private void anaSayfayiYenile() {

        randevulariGetir();
        takvimiGuncelle();
        gunDetaylariniGoster(secilenTarih);
        yaklasanRandevulariGoster();
        istatistikleriGuncelle();
    }
}
