package uret;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import zemin.Zemin;
import zemin.DuzZemin;
import zemin.TozZemin;
import zemin.KayaZemini;
import zemin.MetanGolu;
import zemin.BuzZemin;
import zemin.Engel;
import zemin.TeslimRampasi;
import zemin.KaraDelikZemini;

public class ZeminUret {

    private static final Map<Character, Supplier<Zemin>>
        zeminler = new HashMap<>();

    static {
        kaydet('.', DuzZemin::new);
        kaydet('T', TozZemin::new);
        kaydet('K', KayaZemini::new);
        kaydet('~', MetanGolu::new);
        kaydet('I', BuzZemin::new);
        kaydet('X', Engel::new);
        kaydet('H', TeslimRampasi::new);
        kaydet('B', KaraDelikZemini::new);
    }

    public static void kaydet(
            char sembol, Supplier<Zemin> uretici) {

        zeminler.put(sembol, uretici);
    }

    public static boolean varMi(char sembol) {
        return zeminler.containsKey(sembol);
    }

    public static Zemin olustur(char sembol) {

        Supplier<Zemin> uretici =
            zeminler.get(sembol);

        if (uretici == null) {
            throw new IllegalArgumentException(
                "Bilinmeyen zemin: " + sembol
            );
        }

        return uretici.get();
    }
}