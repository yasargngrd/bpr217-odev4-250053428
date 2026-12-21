package siralama;

import model.Randevu;
import java.util.Comparator;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {

    public int compare(Randevu ilk, Randevu ikinci) {
        int fark = ilk.getBolum().compareTo(ikinci.getBolum());
        return fark == 0 ? ilk.getSaat().compareTo(ikinci.getSaat()) : fark;
    }
}
