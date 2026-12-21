package model;



public final class Hasta {
    private final int hastaNo;
    private final int dogumYili;
    private final String adSoyad;

    public Hasta(int no, String ad, int yil) {
        if (no < 100000 || no > 999999 || ad == null || ad.isBlank() || yil < 1900 || yil > 2026) throw new IllegalArgumentException("Hasta bilgisi ge\u00e7ersiz");
        hastaNo = no;
        adSoyad = ad.trim();
        dogumYili = yil;
    }

    public int getHastaNo() {
        return hastaNo;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public int getDogumYili() {
        return dogumYili;
    }

    public boolean equals(Object other) {
        return other instanceof Hasta hasta && hasta.hastaNo == hastaNo;
    }

    public int hashCode() {return Integer.hashCode(hastaNo);}

    public String toString() {
        return hastaNo + " " + adSoyad + " (" + dogumYili + ")";
    }
}
