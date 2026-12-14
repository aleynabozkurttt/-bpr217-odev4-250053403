import model.*;
import yapi.*;
import siralama.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("BPR217 Ödev 4 | Aleyna Bozkurt | 250053403");

        Poliklinik poliklinik = new Poliklinik();

        for (Bolum bolum : Bolum.values()) {
            System.out.println(bolum + " " + bolum.getMuayeneDakikasi());
        }

        Hasta aleyna = new Hasta(100001, "Aleyna Bozkurt", 2004);
        Hasta zeynep = new Hasta(100002, "Zeynep", 2003);
        Hasta elif = new Hasta(100003, "Elif", 2002);
        Hasta mehmet = new Hasta(100004, "Mehmet", 1980);
        Hasta ayse = new Hasta(100005, "Ayşe", 1985);
        Hasta furkan = new Hasta(100006, "Furkan", 2001);

        List<Hasta> hastalar = Arrays.asList(
                aleyna, zeynep, elif, mehmet, ayse, furkan);

        for (Hasta hasta : hastalar) {
            poliklinik.hastaKaydet(hasta);
        }

        System.out.println(poliklinik.hastaKaydet(
                new Hasta(100001, "Aleyna", 2004)));

        System.out.println("Hasta sayısı: " + poliklinik.hastaSayisi());

        poliklinik.randevuOlustur(aleyna, Bolum.GOZ, "09:00");
        poliklinik.randevuOlustur(zeynep, Bolum.GOZ, "10:00");
        poliklinik.randevuOlustur(elif, Bolum.GOZ, "11:00");
        poliklinik.randevuOlustur(mehmet, Bolum.DAHILIYE, "09:30");
        poliklinik.randevuOlustur(ayse, Bolum.DAHILIYE, "10:30");
        poliklinik.randevuOlustur(furkan, Bolum.DAHILIYE, "11:30");
        poliklinik.randevuOlustur(aleyna, Bolum.KBB, "13:00");
        poliklinik.randevuOlustur(elif, Bolum.KBB, "14:00");
        poliklinik.randevuOlustur(ayse, Bolum.KBB, "15:00");
        poliklinik.randevuOlustur(mehmet, Bolum.GOZ, "14:30");

        try {
            Hasta yeniHasta = new Hasta(100007, "Deniz", 2000);
            poliklinik.randevuOlustur(yeniHasta, Bolum.GOZ, "15:00");
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getMessage());
        }

        bilgileriYazdir(poliklinik);

        Randevu birinci = poliklinik.siradakiniCagir(Bolum.GOZ);
        Randevu ikinci = poliklinik.siradakiniCagir(Bolum.DAHILIYE);

        birinci.durumGuncelle(RandevuDurumu.TAMAMLANDI);
        ikinci.durumGuncelle(RandevuDurumu.GELMEDI);

        try {
            birinci.durumGuncelle(RandevuDurumu.BEKLIYOR);
        } catch (IllegalStateException hata) {
            System.out.println(hata.getMessage());
        }

        bilgileriYazdir(poliklinik);

        poliklinik.randevulariSiraliYazdir(
                new SaateGoreKarsilastirici());

        poliklinik.randevulariSiraliYazdir(
                new BolumVeSaateGoreKarsilastirici());

        Yardimci.listeyiYazdir("Hastalar", hastalar);
        Yardimci.listeyiYazdir("Randevular", poliklinik.getRandevular());
    }

    public static void bilgileriYazdir(Poliklinik poliklinik) {
        System.out.println(poliklinik.bolumBazindaBekleyenSayisi());
        System.out.println("En kalabalık: " + poliklinik.enKalabalikBolum());

        for (Bolum bolum : Bolum.values()) {
            System.out.println(bolum + ": "
                    + poliklinik.tahminiBeklemeDakikasi(bolum) + " dakika");
        }
    }
}
