package yetenek;

import uygulama.Robot;
import uygulama.Harita;
import uygulama.HareketSonucu;
import zemin.Zemin;

public enum BuzDavranisi {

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

    KAYAN {

        @Override
        public HareketSonucu uygula(
                Robot robot,
                Harita harita,
                int hedefX,
                int hedefY,
                int maliyet) {

            int sonX = hedefX;
            int sonY = hedefY;

            int dx = robot.getYon().getDx();
            int dy = robot.getYon().getDy();

            while (true) {

                int sonrakiX = sonX + dx;
                int sonrakiY = sonY + dy;

                if (!harita.sinirIcindeMi(
                        sonrakiX, sonrakiY)) {
                    break;
                }

                if (harita.robotVarMi(
                        sonrakiX, sonrakiY)) {
                    break;
                }

                Zemin sonrakiZemin =
                    harita.getZemin(
                        sonrakiX, sonrakiY
                    );

                if (!sonrakiZemin.kayganMi()) {
                    break;
                }

                sonX = sonrakiX;
                sonY = sonrakiY;
            }

            return HareketSonucu.hareket(
                sonX, sonY, maliyet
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