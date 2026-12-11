package yapi;

import java.util.List;
import java.util.ArrayList;

public class Kuyruk<T> {

    private List<T> elemanlar = new ArrayList<>();

    public void ekle(T eleman) {
        elemanlar.add(eleman);
    }

    public T siradakiniAl() {
        if (bosMu()) {
            throw new IllegalStateException("Kuyruk bos");
        }

        return elemanlar.remove(0);
    }

    public T ilkineBak() {
        if (bosMu()) {
            return null;
        }

        return elemanlar.get(0);
    }

    public boolean bosMu() {
        return elemanlar.isEmpty();
    }

    public int boyut() {
        return elemanlar.size();
    }
}
