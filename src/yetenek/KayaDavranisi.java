package yetenek;

import uygulama.Robot;
import uygulama.Harita;
import uygulama.HareketSonucu;
import zemin.Zemin;
import sabitler.Sabitler;

public enum KayaDavranisi {

    NORMAL {

        @Override
        public HareketSonucu uygula(
                Robot robot,
                Harita harita,
                int hedefX,
                int hedefY,
                int maliyet) {

            return HareketSonucu.hareket(
                hedefX, hedefY, maliyet
            );
        }
    },

    ATLAYAN {

        @Override
        public HareketSonucu uygula(
                Robot robot,
                Harita harita,
                int hedefX,
                int hedefY,
                int maliyet) {

			int inisX = hedefX
                    + robot.getYon().getDx();

            int inisY = hedefY
                    + robot.getYon().getDy();

            if (!harita.sinirIcindeMi(inisX, inisY)) {
                return HareketSonucu.engel();
            }

            if (harita.robotVarMi(inisX, inisY)) {
                return HareketSonucu.engel();
            }

            Zemin inisZemini =
                harita.getZemin(inisX, inisY);

            if (!inisZemini.iniseUygunMu()) {
                return HareketSonucu.engel();
            }

            // Rampaya inişte 1 enerji kuralı
            if (inisZemini.teslimRampasiMi()) {
                maliyet = Sabitler.RAMPA_MALIYETI;
            }

            return HareketSonucu.hareket(
                inisX, inisY, maliyet
            );
        }
    };

    public abstract HareketSonucu uygula(
        Robot robot,
        Harita harita,
        int hedefX,
        int hedefY,
        int maliyet
    );
}