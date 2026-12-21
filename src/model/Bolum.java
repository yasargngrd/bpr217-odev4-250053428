package model;



public enum Bolum {
    DAHILIYE("Dahiliye",15),GOZ("Göz",10),ORTOPEDI("Ortopedi",20),KBB("Kulak Burun Boğaz",12);
    private final String gorunenAd;
    private final int muayeneDakikasi;
    Bolum(String ad,int dakika) {gorunenAd=ad;muayeneDakikasi=dakika;}
    public String getGorunenAd() {return gorunenAd;}
    public int getMuayeneDakikasi() {return muayeneDakikasi;}
    public String toString() {return gorunenAd;}
}
