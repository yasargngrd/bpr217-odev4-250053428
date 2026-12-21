import model.Bolum;
import model.RandevuDurumu;
import model.Hasta;
import model.Randevu;
import yapi.Kuyruk;
import yapi.Yardimci;
import java.util.Objects;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Comparator;

public class Poliklinik {
    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        return kayitliHastalar.add(Objects.requireNonNull(hasta));
    }

    public int hastaSayisi() {
        return kayitliHastalar.size();
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (!kayitliHastalar.contains(hasta)) throw new IllegalArgumentException("Hasta kayd\u0131 yok");
        Randevu yeni = new Randevu(hasta, bolum, saat);
        randevular.add(yeni);
        if (!bekleyenler.containsKey(bolum)) bekleyenler.put(bolum, new Kuyruk<>());
        bekleyenler.get(bolum).ekle(yeni);
        return yeni;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
        if (kuyruk == null || kuyruk.bosMu()) {
            System.out.println(bolum + " b\u00f6l\u00fcm\u00fcnde bekleyen hasta yok");
            return null;
        }
        Randevu siradaki = kuyruk.siradakiniAl();
        siradaki.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println("\u00c7a\u011fr\u0131lan: " + siradaki.getHasta().getAdSoyad());
        return siradaki;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> sonuc = new EnumMap<>(Bolum.class);
        for (Bolum bolum : Bolum.values()) sonuc.put(bolum, bekleyenler.containsKey(bolum) ? bekleyenler.get(bolum).boyut() : 0);
        return sonuc;
    }

    public Bolum enKalabalikBolum() {
        Bolum sonuc = null;
        int enFazla = 0;
        for (var kayit : bolumBazindaBekleyenSayisi().entrySet()) {
            if (kayit.getValue() > enFazla) {
                sonuc = kayit.getKey();
                enFazla = kayit.getValue();
            }
        }
        return sonuc;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        return bolumBazindaBekleyenSayisi().get(bolum) * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> kopya = new ArrayList<>(randevular);
        kopya.sort(karsilastirici);
        Yardimci.listeyiYazdir(karsilastirici.getClass().getSimpleName(), kopya);
    }
}
