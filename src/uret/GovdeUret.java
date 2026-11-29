package uret;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import RobotGovdesi.Govde;
import RobotGovdesi.PaletliGovde;
import RobotGovdesi.SicrayanGovde;
import RobotGovdesi.HavaliGovde;
import RobotGovdesi.KizakliGovde;
import RobotGovdesi.YercekimiKalkanliGovde;

public class GovdeUret {

    private static final Map<String, Supplier<Govde>>
        govdeler = new HashMap<>();

    static {
        kaydet("PALETLI", PaletliGovde::new);
        kaydet("SICRAYAN", SicrayanGovde::new);
        kaydet("HAVALI", HavaliGovde::new);
        kaydet("KIZAKLI", KizakliGovde::new);
        kaydet("YERCEKIMI_KALKANLI", YercekimiKalkanliGovde::new);
    }

    public static void kaydet(
            String ad, Supplier<Govde> uretici) {

        govdeler.put(ad, uretici);
    }

    public static boolean varMi(String ad) {
        return govdeler.containsKey(ad);
    }

    public static Govde olustur(String ad) {

        Supplier<Govde> uretici = govdeler.get(ad);

        if (uretici == null) {
            throw new IllegalArgumentException(
                "Bilinmeyen govde: " + ad
            );
        }

        return uretici.get();
    }
}