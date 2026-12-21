package model;

import java.util.Objects;

public class Randevu {
    private final Hasta hasta;
    private final Bolum bolum;
    private final String saat;
    private RandevuDurumu durum = RandevuDurumu.BEKLIYOR;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (saat == null || !saat.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) throw new IllegalArgumentException("Saat bi\u00e7imi HH:mm olmal\u0131");
        this.hasta = Objects.requireNonNull(hasta);
        this.bolum = Objects.requireNonNull(bolum);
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
        if (durum.kapandiMi()) throw new IllegalStateException("Kapanm\u0131\u015f randevu de\u011fi\u015ftirilemez");
        durum = Objects.requireNonNull(yeniDurum);
    }

    public String toString() {
        return saat + " " + bolum + " / " + hasta.getAdSoyad() + " / " + durum;
    }
}
