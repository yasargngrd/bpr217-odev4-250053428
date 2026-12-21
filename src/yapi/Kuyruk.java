package yapi;

import java.util.List;
import java.util.LinkedList;

public class Kuyruk<T> {
    private final List<T> elemanlar = new LinkedList<>();

    public void ekle(T eleman) {
        elemanlar.add(eleman);
    }

    public T siradakiniAl() {
        if (bosMu()) throw new IllegalStateException("Kuyruk bo\u015f");
        return elemanlar.remove(0);
    }

    public T ilkineBak() {
        return bosMu() ? null : elemanlar.get(0);
    }

    public boolean bosMu() {
        return elemanlar.isEmpty();
    }

    public int boyut() {
        return elemanlar.size();
    }
}
