package model;

public class Randevu {

    private Hasta hasta;
    private Bolum bolum;
    private String saat;
    private RandevuDurumu durum = RandevuDurumu.BEKLIYOR;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (saat == null || !saat.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) {
            throw new IllegalArgumentException("Gecersiz randevu saati");
        }

        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (durum.kapandiMi()) {
            throw new IllegalStateException("Randevu zaten kapanmis");
        }

        durum = yeniDurum;
    }

    public String toString() {
        return hasta.getAdSoyad() + " " + bolum + " " + saat + " " + durum;
    }
}
