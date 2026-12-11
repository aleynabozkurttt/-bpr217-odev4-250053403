package model;

public class Hasta {

    private int hastaNo;
    private String adSoyad;
    private int dogumYili;

    public Hasta(int hastaNo, String adSoyad, int dogumYili) {
        if (hastaNo < 100000 || hastaNo > 999999) {
            throw new IllegalArgumentException("Gecersiz hasta numarasi");
        }

        if (adSoyad == null || adSoyad.trim().isEmpty()) {
            throw new IllegalArgumentException("Hasta adi bos olamaz");
        }

        if (dogumYili < 1900 || dogumYili > 2026) {
            throw new IllegalArgumentException("Gecersiz dogum yili");
        }

        this.hastaNo = hastaNo;
        this.adSoyad = adSoyad;
        this.dogumYili = dogumYili;
    }

    public int getHastaNo() {
        return hastaNo;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public int getDogumYili() {
        return dogumYili;
    }

    public boolean equals(Object nesne) {
        if (nesne instanceof Hasta) {
            Hasta hasta = (Hasta) nesne;
            return hastaNo == hasta.hastaNo;
        }

        return false;
    }

    public int hashCode() {
        return hastaNo;
    }

    public String toString() {
        return hastaNo + " " + adSoyad + " " + dogumYili;
    }
}
