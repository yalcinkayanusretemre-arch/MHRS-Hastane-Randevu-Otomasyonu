
package com.mhrs.dao;

import com.mhrs.utils.Oturum;
import com.mhrs.database.DBConnection;
import com.mhrs.model.Kullanici;
import org.mindrot.jbcrypt.BCrypt;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class KullaniciDAO {

    // KULLANICI KAYIT
    public boolean kullaniciKaydet(Kullanici kullanici) {

        String sql = "INSERT INTO Kullanicilar "
                + "(Ad, Soyad, TCNo, Telefon, Email, SifreHash) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String sifreHash = kullanici.getSifreHash();

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, kullanici.getAd());
                statement.setString(2, kullanici.getSoyad());
                statement.setString(3, kullanici.getTcNo());
                statement.setString(4, kullanici.getTelefon());
                statement.setString(5, kullanici.getEmail());
                statement.setString(6, sifreHash);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {

            System.out.println("KULLANICI KAYIT HATASI!");
            e.printStackTrace();

            return false;
        }
    }

    // KULLANICI GİRİŞ
    public boolean girisYap(String email, String sifre) {

        String sql = "SELECT KullaniciID, SifreHash "
                + "FROM Kullanicilar "
                + "WHERE Email = ? AND AktifMi = 1";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, email);

                try (ResultSet rs = statement.executeQuery()) {

                    if (rs.next()) {

                        String kayitliHash = rs.getString("SifreHash");

                        if (BCrypt.checkpw(sifre, kayitliHash)) {

                            Oturum.setKullaniciID(
                                    rs.getInt("KullaniciID")
                            );

                            return true;
                        }
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("GIRIS HATASI!");
            e.printStackTrace();
        }

        return false;
    }

    // KULLANICI BİLGİLERİNİ GETİR
    public String[] kullaniciBilgileriniGetir(int kullaniciID) {

        String sql = "SELECT Ad, Soyad, TCNo, Telefon, Email "
                + "FROM Kullanicilar "
                + "WHERE KullaniciID = ? AND AktifMi = 1";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, kullaniciID);

                try (ResultSet rs = statement.executeQuery()) {

                    if (rs.next()) {

                        return new String[]{
                                rs.getString("Ad"),
                                rs.getString("Soyad"),
                                rs.getString("TCNo"),
                                rs.getString("Telefon"),
                                rs.getString("Email")
                        };
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("PROFIL BILGILERI GETIRME HATASI!");
            e.printStackTrace();
        }

        return null;
    }

    // TELEFON VE E-POSTA GÜNCELLE
    public boolean kullaniciBilgileriniGuncelle(
            int kullaniciID,
            String telefon,
            String email
    ) {

        String sql = "UPDATE Kullanicilar "
                + "SET Telefon = ?, Email = ? "
                + "WHERE KullaniciID = ? AND AktifMi = 1";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, telefon);
                statement.setString(2, email);
                statement.setInt(3, kullaniciID);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {

            System.out.println("PROFIL GUNCELLEME HATASI!");
            e.printStackTrace();

            return false;
        }
    }

    // ŞİFRE DEĞİŞTİR
    public boolean sifreDegistir(
            int kullaniciID,
            String mevcutSifre,
            String yeniSifre
    ) {

        String sorgu = "SELECT SifreHash FROM Kullanicilar "
                + "WHERE KullaniciID = ? AND AktifMi = 1";

        String guncelle = "UPDATE Kullanicilar "
                + "SET SifreHash = ? "
                + "WHERE KullaniciID = ? AND AktifMi = 1";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            // Önce mevcut şifreyi kontrol et
            try (PreparedStatement statement =
                         connection.prepareStatement(sorgu)) {

                statement.setInt(1, kullaniciID);

                try (ResultSet rs = statement.executeQuery()) {

                    if (!rs.next()) {
                        return false;
                    }

                    String kayitliHash = rs.getString("SifreHash");

                    if (!BCrypt.checkpw(mevcutSifre, kayitliHash)) {
                        return false;
                    }
                }
            }

            // Yeni şifreyi hash yap
            String yeniHash = sifreHashOlustur(yeniSifre);

            // Veritabanına kaydet
            try (PreparedStatement statement =
                         connection.prepareStatement(guncelle)) {

                statement.setString(1, yeniHash);
                statement.setInt(2, kullaniciID);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {

            System.out.println("SIFRE DEGISTIRME HATASI!");
            e.printStackTrace();

            return false;
        }
    }

    // ŞİFRE HASH OLUŞTUR
    public String sifreHashOlustur(String sifre) {

        return BCrypt.hashpw(sifre, BCrypt.gensalt(12));
    }
    // ŞİFREMİ UNUTTUM - E-POSTA VE T.C. İLE ŞİFRE SIFIRLAMA
public boolean sifreSifirla(
        String email,
        String tcNo,
        String yeniSifre
) {

    String sql = "UPDATE Kullanicilar "
            + "SET SifreHash = ? "
            + "WHERE Email = ? AND TCNo = ? AND AktifMi = 1";

    try (Connection connection = DBConnection.getConnection()) {

        if (connection == null) {
            return false;
        }

        String yeniHash = sifreHashOlustur(yeniSifre);

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, yeniHash);
            statement.setString(2, email);
            statement.setString(3, tcNo);

            return statement.executeUpdate() == 1;
        }

    } catch (SQLException e) {

        System.out.println("SIFRE SIFIRLAMA HATASI!");
        e.printStackTrace();

        return false;
    }
}
// SAĞLIK BİLGİLERİ TAMAMLANMIŞ MI?
public boolean saglikBilgileriTamamMi(int kullaniciID) {

    String sql = "SELECT BoyCm, KiloKg, Yas, Cinsiyet, HastalikVarMi "
            + "FROM Kullanicilar WHERE KullaniciID = ? AND AktifMi = 1";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, kullaniciID);

        try (ResultSet rs = statement.executeQuery()) {

            if (rs.next()) {
                return rs.getObject("BoyCm") != null
                        && rs.getObject("KiloKg") != null
                        && rs.getObject("Yas") != null
                        && rs.getString("Cinsiyet") != null
                        && rs.getObject("HastalikVarMi") != null;
            }
        }

    } catch (SQLException e) {
        System.out.println("SAĞLIK BİLGİSİ KONTROL HATASI!");
        e.printStackTrace();
    }

    return false;
}
// SAĞLIK BİLGİLERİNİ GETİR
public String[] saglikBilgileriniGetir(int kullaniciID) {

    String sql = "SELECT BoyCm, KiloKg, Yas, Cinsiyet, "
            + "HastalikVarMi, HastalikAciklama "
            + "FROM Kullanicilar WHERE KullaniciID = ? AND AktifMi = 1";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, kullaniciID);

        try (ResultSet rs = statement.executeQuery()) {

            if (rs.next()) {

                return new String[]{
                        rs.getString("BoyCm"),
                        rs.getString("KiloKg"),
                        rs.getString("Yas"),
                        rs.getString("Cinsiyet"),
                        rs.getString("HastalikVarMi"),
                        rs.getString("HastalikAciklama")
                };
            }
        }

    } catch (SQLException e) {
        System.out.println("SAĞLIK BİLGİLERİ GETİRME HATASI!");
        e.printStackTrace();
    }

    return null;
}
// SAĞLIK BİLGİLERİNİ KAYDET / GÜNCELLE
public boolean saglikBilgileriniKaydet(
        int kullaniciID,
        int boy,
        double kilo,
        int yas,
        String cinsiyet,
        boolean hastalikVarMi,
        String hastalikAciklama
) {

    String sql = "UPDATE Kullanicilar SET "
            + "BoyCm = ?, "
            + "KiloKg = ?, "
            + "Yas = ?, "
            + "Cinsiyet = ?, "
            + "HastalikVarMi = ?, "
            + "HastalikAciklama = ? "
            + "WHERE KullaniciID = ? AND AktifMi = 1";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, boy);
        statement.setBigDecimal(2, BigDecimal.valueOf(kilo));
        statement.setInt(3, yas);
        statement.setString(4, cinsiyet);
        statement.setBoolean(5, hastalikVarMi);

        if (hastalikVarMi && hastalikAciklama != null
                && !hastalikAciklama.trim().isEmpty()) {
            statement.setString(6, hastalikAciklama.trim());
        } else {
            statement.setNull(6, java.sql.Types.NVARCHAR);
        }

        statement.setInt(7, kullaniciID);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("SAĞLIK BİLGİLERİ KAYDETME HATASI!");
        e.printStackTrace();
    }

    return false;
}

}
