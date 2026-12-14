
package com.mhrs.model;

public class Kullanici {

    private int kullaniciID;
    private String ad;
    private String soyad;
    private String tcNo;
    private String telefon;
    private String email;
    private String sifreHash;
    private String rol;

    public Kullanici(String ad, String soyad, String tcNo,
                     String telefon, String email, String sifreHash) {

        this.ad = ad;
        this.soyad = soyad;
        this.tcNo = tcNo;
        this.telefon = telefon;
        this.email = email;
        this.sifreHash = sifreHash;
        this.rol = "HASTA";
    }

    public int getKullaniciID() {
        return kullaniciID;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getTcNo() {
        return tcNo;
    }

    public String getTelefon() {
        return telefon;
    }

    public String getEmail() {
        return email;
    }

    public String getSifreHash() {
        return sifreHash;
    }

    public String getRol() {
        return rol;
    }
}
