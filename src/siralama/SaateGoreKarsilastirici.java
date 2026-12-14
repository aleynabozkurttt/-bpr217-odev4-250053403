package siralama;

import model.Randevu;
import java.util.Comparator;

public class SaateGoreKarsilastirici implements Comparator<Randevu> {

    public int compare(Randevu birinci, Randevu ikinci) {
        return birinci.getSaat().compareTo(ikinci.getSaat());
    }
}
