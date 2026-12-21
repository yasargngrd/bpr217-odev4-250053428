package siralama;

import model.Randevu;
import java.util.Comparator;

public class SaateGoreKarsilastirici implements Comparator<Randevu> {

    public int compare(Randevu ilk, Randevu ikinci) {
        return ilk.getSaat().compareTo(ikinci.getSaat());
    }
}
