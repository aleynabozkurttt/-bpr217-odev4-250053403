package siralama;

import model.Randevu;
import java.util.Comparator;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {

    public int compare(Randevu birinci, Randevu ikinci) {
        int sonuc = birinci.getBolum().compareTo(ikinci.getBolum());

        if (sonuc == 0) {
            return birinci.getSaat().compareTo(ikinci.getSaat());
        }

        return sonuc;
    }
}
