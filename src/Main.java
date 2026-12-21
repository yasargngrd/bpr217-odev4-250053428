import java.util.Locale;
import model.Bolum;
import model.RandevuDurumu;
import model.Hasta;
import model.Randevu;
import yapi.Yardimci;
import siralama.SaateGoreKarsilastirici;
import siralama.BolumVeSaateGoreKarsilastirici;
import java.util.List;
import java.util.ArrayList;


public class Main {

    static void ozet(Poliklinik klinik) {
        System.out.println(klinik.bolumBazindaBekleyenSayisi() + " En kalabal\u0131k: " + klinik.enKalabalikBolum());
        for (Bolum bolum : Bolum.values()) System.out.println(bolum + " bekleme: " + klinik.tahminiBeklemeDakikasi(bolum) + " dk");
    }

    public static void main(String[] args) {
        System.out.println("BPR217 \u00d6dev 4 | Ya\u015far G\u00fcng\u00f6rd\u00fc | 250053428");
        for (Bolum bolum : Bolum.values()) System.out.println(bolum + " " + bolum.getMuayeneDakikasi() + " dk");
        Poliklinik klinik = new Poliklinik();
        List<Hasta> hastalar = new ArrayList<>();
        for (String ad : List.of("Ada Er", "Bora \u00d6z", "Can Ak", "Duru Uz", "Ece Al", "F\u0131rat El")) {
            Hasta hasta = new Hasta(100001 + hastalar.size(), ad, 1990 + hastalar.size());
            klinik.hastaKaydet(hasta);
            hastalar.add(hasta);
        }
        System.out.println("Tekrar kay\u0131t: " + klinik.hastaKaydet(new Hasta(100001, "Ada Er", 1990)) + " Hasta say\u0131s\u0131: " + klinik.hastaSayisi());
        List<Randevu> kayitlar = new ArrayList<>();
        for (int sira = 0; sira < 10; sira++) kayitlar.add(klinik.randevuOlustur(hastalar.get(sira % 6), Bolum.values()[sira % 3], String.format(Locale.ROOT, "%02d:%02d", 9 + sira / 3, (sira % 3) * 15)));
        try {
            klinik.randevuOlustur(new Hasta(999999, "Deniz Ay", 2000), Bolum.GOZ, "15:30");
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getMessage());
        }
        ozet(klinik);
        Randevu ilk = klinik.siradakiniCagir(Bolum.DAHILIYE);
        ilk.durumGuncelle(RandevuDurumu.TAMAMLANDI);
        klinik.siradakiniCagir(Bolum.GOZ).durumGuncelle(RandevuDurumu.GELMEDI);
        try {
            ilk.durumGuncelle(RandevuDurumu.BEKLIYOR);
        } catch (IllegalStateException hata) {
            System.out.println(hata.getMessage());
        }
        ozet(klinik);
        klinik.randevulariSiraliYazdir(new SaateGoreKarsilastirici());
        klinik.randevulariSiraliYazdir(new BolumVeSaateGoreKarsilastirici());
        Yardimci.listeyiYazdir("Hastalar", hastalar);
        Yardimci.listeyiYazdir("Kay\u0131t s\u0131ras\u0131", kayitlar);
    }
}
