package yapi;

import java.util.List;

public class Yardimci {

    public static <T>void listeyiYazdir(String baslik, List<T> liste) {
        System.out.println(baslik);
        int sira = 1;
        for (T eleman : liste) System.out.println(sira++ + ". " + eleman);
    }
}
