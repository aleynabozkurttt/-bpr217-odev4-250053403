import model.*;
import yapi.*;
import java.util.*;

public class Poliklinik {

    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        return kayitliHastalar.add(hasta);
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (!kayitliHastalar.contains(hasta)) {
            throw new IllegalArgumentException("Hasta kayıtlı değil");
        }

        Randevu randevu = new Randevu(hasta, bolum, saat);
        randevular.add(randevu);

        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<Randevu>());
        }

        bekleyenler.get(bolum).ekle(randevu);
        return randevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        if (!bekleyenler.containsKey(bolum) || bekleyenler.get(bolum).bosMu()) {
            System.out.println(bolum + " bölümünde bekleyen hasta yok");
            return null;
        }

        Randevu randevu = bekleyenler.get(bolum).siradakiniAl();
        randevu.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println(randevu.getHasta().getAdSoyad());
        return randevu;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> sayilar = new HashMap<>();

        for (Bolum bolum : Bolum.values()) {
            int sayi = 0;

            if (bekleyenler.containsKey(bolum)) {
                sayi = bekleyenler.get(bolum).boyut();
            }

            sayilar.put(bolum, sayi);
        }

        return sayilar;
    }

    public Bolum enKalabalikBolum() {
        Bolum sonuc = null;
        int enFazla = 0;

        for (Bolum bolum : Bolum.values()) {
            int sayi = bolumBazindaBekleyenSayisi().get(bolum);

            if (sayi > enFazla) {
                enFazla = sayi;
                sonuc = bolum;
            }
        }

        return sonuc;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        return bolumBazindaBekleyenSayisi().get(bolum)
                * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> kopya = new ArrayList<>(randevular);
        kopya.sort(karsilastirici);

        for (Randevu randevu : kopya) {
            System.out.println(randevu);
        }
    }

    public int hastaSayisi() {
        return kayitliHastalar.size();
    }

    public List<Randevu> getRandevular() {
        return randevular;
    }
}
