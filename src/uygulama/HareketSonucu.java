package uygulama;

public class HareketSonucu {

    private final int hedefX;
    private final int hedefY;
    private final int maliyet;
    private final boolean hareketVar;
    private final boolean devamEtsin;

    private HareketSonucu(
            int hedefX,
            int hedefY,
            int maliyet,
            boolean hareketVar,
            boolean devamEtsin) {

        this.hedefX = hedefX;
        this.hedefY = hedefY;
        this.maliyet = maliyet;
        this.hareketVar = hareketVar;
        this.devamEtsin = devamEtsin;
    }

    public static HareketSonucu hareket(
            int x, int y, int maliyet) {

        return new HareketSonucu(
            x, y, maliyet, true, true
        );
    }

    public static HareketSonucu engel() {

        return new HareketSonucu(
            0, 0, 0, false, false
        );
    }

    public static HareketSonucu savrulma(
            int maliyet) {

        return new HareketSonucu(
            0, 0, maliyet, false, false
        );
    }

    public int getHedefX() {
        return hedefX;
    }

    public int getHedefY() {
        return hedefY;
    }

    public int getMaliyet() {
        return maliyet;
    }

    public boolean hareketVarMi() {
        return hareketVar;
    }

    public boolean devamEtsinMi() {
        return devamEtsin;
    }
}