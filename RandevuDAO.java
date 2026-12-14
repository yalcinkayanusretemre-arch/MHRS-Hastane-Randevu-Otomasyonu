
package com.mhrs.dao;

import com.mhrs.database.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.Time;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

import java.util.ArrayList;
import java.util.List;

public class RandevuDAO {

    // ComboBox içinde gösterilecek kayıt
    public static class Secim {

        private final int id;
        private final String ad;

        public Secim(int id, String ad) {
            this.id = id;
            this.ad = ad;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return ad;
        }
    }

    // Hastaneleri getir
    public List<Secim> hastaneleriGetir() {

        List<Secim> liste = new ArrayList<>();

        String sql = """
                SELECT HastaneID, HastaneAdi
                FROM Hastaneler
                WHERE AktifMi = 1
                ORDER BY HastaneAdi
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(new Secim(
                        rs.getInt("HastaneID"),
                        rs.getString("HastaneAdi")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // Branşları getir
    public List<Secim> branslariGetir() {

        List<Secim> liste = new ArrayList<>();

        String sql = """
                SELECT BransID, BransAdi
                FROM Branslar
                ORDER BY BransAdi
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(new Secim(
                        rs.getInt("BransID"),
                        rs.getString("BransAdi")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // Hastane ve branşa göre doktorları getir
    public List<Secim> doktorlariGetir(int hastaneID, int bransID) {

        List<Secim> liste = new ArrayList<>();

        String sql = """
                SELECT DoktorID, Ad, Soyad
                FROM Doktorlar
                WHERE HastaneID = ?
                AND BransID = ?
                AND AktifMi = 1
                ORDER BY Ad, Soyad
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hastaneID);
            ps.setInt(2, bransID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String doktorAdi = "Dr. "
                            + rs.getString("Ad") + " "
                            + rs.getString("Soyad");

                    liste.add(new Secim(
                            rs.getInt("DoktorID"),
                            doktorAdi
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // Java gününü veritabanındaki Türkçe gün adına çevir
    private String gunuTurkceyeCevir(DayOfWeek gun) {

        switch (gun) {
            case MONDAY:
                return "pazartesi";
            case TUESDAY:
                return "salı";
            case WEDNESDAY:
                return "carsamba";
            case THURSDAY:
                return "perşembe";
            case FRIDAY:
                return "cuma";
            case SATURDAY:
                return "cumartesi";
            case SUNDAY:
                return "pazar";
            default:
                return "";
        }
    }

    // Doktorun seçilen gündeki çalışma saatlerini getir
    public List<String> calismaSaatleriniGetir(
            int doktorID, LocalDate tarih) {

        List<String> saatler = new ArrayList<>();

        String sql = """
                SELECT BaslangicSaati, BitisSaati
                FROM DoktorCalismaSaatleri
                WHERE DoktorID = ?
                AND LOWER(Gun) = ?
                AND AktifMi = 1
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, doktorID);
            ps.setString(2, gunuTurkceyeCevir(tarih.getDayOfWeek()));

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    LocalTime baslangic = rs.getTime(
                            "BaslangicSaati").toLocalTime();

                    LocalTime bitis = rs.getTime(
                            "BitisSaati").toLocalTime();

                    while (!baslangic.plusMinutes(30).isAfter(bitis)) {

                        saatler.add(baslangic.toString());
                        baslangic = baslangic.plusMinutes(30);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return saatler;
    }

    // Doktorun seçilen tarihte dolu olan saatlerini getir
    public List<String> doluSaatleriGetir(
            int doktorID, LocalDate tarih) {

        List<String> saatler = new ArrayList<>();

        String sql = """
                SELECT Saat
                FROM Randevular
                WHERE DoktorID = ?
                AND Tarih = ?
                AND Durum <> 'IPTAL'
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, doktorID);
            ps.setDate(2, Date.valueOf(tarih));

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Time saat = rs.getTime("Saat");

                    if (saat != null) {
                        saatler.add(saat.toLocalTime().toString());
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return saatler;
    }

    // Doktorun seçilen tarihte ve saatte çalıştığını kontrol et
    private boolean calismaSaatiUygunMu(
            Connection conn,
            int doktorID,
            LocalDate tarih,
            LocalTime saat) throws SQLException {

        String sql = """
                SELECT BaslangicSaati, BitisSaati
                FROM DoktorCalismaSaatleri
                WHERE DoktorID = ?
                AND LOWER(Gun) = ?
                AND AktifMi = 1
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, doktorID);
            ps.setString(2, gunuTurkceyeCevir(tarih.getDayOfWeek()));

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    LocalTime baslangic =
                            rs.getTime("BaslangicSaati").toLocalTime();

                    LocalTime bitis =
                            rs.getTime("BitisSaati").toLocalTime();

                    boolean baslangictanSonra =
                            !saat.isBefore(baslangic);

                    boolean bitistenOnce =
                            !saat.plusMinutes(30).isAfter(bitis);

                    boolean yarimSaatlikAralik =
                            java.time.Duration.between(
                                    baslangic, saat
                            ).toMinutes() % 30 == 0;

                    if (baslangictanSonra
                            && bitistenOnce
                            && yarimSaatlikAralik) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    // Randevu oluştur
    public boolean randevuOlustur(
            int kullaniciID,
            int doktorID,
            LocalDate tarih,
            String saat) {

        String sql = """
                INSERT INTO Randevular
                (KullaniciID, DoktorID, Tarih, Saat, Durum, KayitTarihi)
                VALUES (?, ?, ?, ?, 'BEKLIYOR', GETDATE())
                """;

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, kullaniciID);
                ps.setInt(2, doktorID);
                ps.setDate(3, Date.valueOf(tarih));
                ps.setTime(4, Time.valueOf(LocalTime.parse(saat)));

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("RANDEVU KAYIT HATASI!");
            e.printStackTrace();
            return false;
        }
    }

    // Randevu iptal et
    public boolean randevuIptalEt(
            int randevuID,
            int kullaniciID) {

        String sql = """
                UPDATE Randevular
                SET Durum = 'IPTAL'
                WHERE RandevuID = ?
                AND KullaniciID = ?
                AND Durum IN ('BEKLIYOR', 'ONAYLANDI')
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, randevuID);
            ps.setInt(2, kullaniciID);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Randevu güncelle
    public boolean randevuGuncelle(
            int randevuID,
            int kullaniciID,
            int doktorID,
            LocalDate tarih,
            String saat) {

        String kontrolSQL = """
                SELECT RandevuID
                FROM Randevular
                WHERE RandevuID = ?
                AND KullaniciID = ?
                AND Durum IN ('BEKLIYOR', 'ONAYLANDI')
                """;

        String dolulukSQL = """
                SELECT COUNT(*)
                FROM Randevular
                WHERE DoktorID = ?
                AND Tarih = ?
                AND Saat = ?
                AND Durum <> 'IPTAL'
                AND RandevuID <> ?
                """;

        String guncelleSQL = """
                UPDATE Randevular
                SET DoktorID = ?,
                    Tarih = ?,
                    Saat = ?
                WHERE RandevuID = ?
                AND KullaniciID = ?
                AND Durum IN ('BEKLIYOR', 'ONAYLANDI')
                """;

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return false;
            }

            conn.setAutoCommit(false);

            try {

                // Randevu bu kullanıcıya mı ait?
                try (PreparedStatement ps =
                             conn.prepareStatement(kontrolSQL)) {

                    ps.setInt(1, randevuID);
                    ps.setInt(2, kullaniciID);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }
                    }
                }

                LocalTime secilenSaat = LocalTime.parse(saat);

                // Doktor o gün ve saatte çalışıyor mu?
                if (!calismaSaatiUygunMu(
                        conn, doktorID, tarih, secilenSaat)) {

                    conn.rollback();
                    return false;
                }

                // Seçilen saat başka bir randevuya ait mi?
                try (PreparedStatement ps =
                             conn.prepareStatement(dolulukSQL)) {

                    ps.setInt(1, doktorID);
                    ps.setDate(2, Date.valueOf(tarih));
                    ps.setTime(3, Time.valueOf(secilenSaat));
                    ps.setInt(4, randevuID);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next() && rs.getInt(1) > 0) {
                            conn.rollback();
                            return false;
                        }
                    }
                }

                // Randevuyu güncelle
                try (PreparedStatement ps =
                             conn.prepareStatement(guncelleSQL)) {

                    ps.setInt(1, doktorID);
                    ps.setDate(2, Date.valueOf(tarih));
                    ps.setTime(3, Time.valueOf(secilenSaat));
                    ps.setInt(4, randevuID);
                    ps.setInt(5, kullaniciID);

                    boolean sonuc = ps.executeUpdate() > 0;

                    if (sonuc) {
                        conn.commit();
                        return true;
                    } else {
                        conn.rollback();
                        return false;
                    }
                }

            } catch (SQLException e) {
                conn.rollback();
                throw e;

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("RANDEVU GÜNCELLEME HATASI!");
            e.printStackTrace();
            return false;
        }
    }

    
public int randevuDoktorIDGetir(int randevuID, int kullaniciID) {

    String sql = """
            SELECT DoktorID
            FROM Randevular
            WHERE RandevuID = ?
            AND KullaniciID = ?
            AND Durum IN ('BEKLIYOR', 'ONAYLANDI')
            """;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, randevuID);
        ps.setInt(2, kullaniciID);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("DoktorID");
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return -1;
}

    // Kullanıcının randevularını getir
    public List<String[]> randevularimiGetir(int kullaniciID) {

        List<String[]> liste = new ArrayList<>();

        String sql = """
                SELECT
                    r.RandevuID,
                    h.HastaneAdi,
                    b.BransAdi,
                    d.Ad,
                    d.Soyad,
                    r.Tarih,
                    r.Saat,
                    r.Durum
                FROM Randevular r
                INNER JOIN Doktorlar d
                    ON r.DoktorID = d.DoktorID
                INNER JOIN Hastaneler h
                    ON d.HastaneID = h.HastaneID
                INNER JOIN Branslar b
                    ON d.BransID = b.BransID
                WHERE r.KullaniciID = ?
                ORDER BY r.Tarih DESC, r.Saat DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, kullaniciID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] satir = {
                            String.valueOf(rs.getInt("RandevuID")),
                            rs.getString("HastaneAdi"),
                            rs.getString("BransAdi"),
                            "Dr. " + rs.getString("Ad")
                                    + " " + rs.getString("Soyad"),
                            rs.getDate("Tarih").toString(),
                            rs.getTime("Saat").toString(),
                            rs.getString("Durum")
                    };

                    liste.add(satir);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }
}
