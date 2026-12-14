
package com.mhrs.utils;

public class Oturum {

    private static int kullaniciID;

    public static void setKullaniciID(int id) {
        kullaniciID = id;
    }

    public static int getKullaniciID() {
        return kullaniciID;
    }

    public static void oturumuKapat() {
        kullaniciID = 0;
    }
}
