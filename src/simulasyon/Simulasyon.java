package simulasyon;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import komut.Komut;

import uygulama.Harita;
import uygulama.Robot;
import uygulama.RobotDurumu;

public class Simulasyon {

    private final Harita harita;
    private final List<Komut> komutlar;
    private final List<Robot> robotlar;
    private int komutIndeksi = 0;
    private int robotIndeksi = 0;
    public Simulasyon(
            Harita harita,
            List<Komut> komutlar) {

        this.harita = harita;
        this.komutlar = new ArrayList<>(komutlar);

        this.robotlar = new ArrayList<>(
            harita.getRobotlar()
        );

        robotlar.sort(
            Comparator.comparingInt(
                Robot::getNumara
            )
        );
        if (robotlar.isEmpty()) {
            throw new IllegalArgumentException(
                "Simulasyon icin en az bir robot gerekli"
            );
        }
    }

public boolean tamamlandiMi() {
    return komutIndeksi >= komutlar.size();
}

public boolean sonrakiIslemiYap() {

    while (!tamamlandiMi()) {

        // Siradaki robot
        Robot robot = robotlar.get(robotIndeksi);

        // Siradaki komut
        Komut komut = komutlar.get(komutIndeksi);

        // Bir sonraki robot icin hazirlan
        robotIndeksi++;

        // Tum robotlar bu komutu tamamladiysa
        // sonraki komuta gec
        if (robotIndeksi >= robotlar.size()) {
            robotIndeksi = 0;
            komutIndeksi++;
        }

        // Pasif robotlar komut uygulamaz
        if (!robot.aktifMi()) {
            continue;
        }

        // Mevcut komut sinifimizi kullaniyoruz
        komut.uygula(robot, harita);

        return true;
    }

    return false;
}


    public void calistir() {

        for (Komut komut : komutlar) {

            for (Robot robot : robotlar) {

                if (robot.aktifMi()) {

                    komut.uygula(
                        robot, harita
                    );
                }
            }
        }
    }

    public void sonuclariYazdir() {

        int teslimSayisi = 0;
        int kalanEnerji = 0;

        for (Robot robot : robotlar) {

          System.out.println(   robot.sonucSatiri());

            kalanEnerji += robot.getEnerji();

            if (robot.getDurum()
                    == RobotDurumu.Teslim_Eden) {

                teslimSayisi++;
            }
        }

        System.out.println(
            "TESLIM " + teslimSayisi
        );

        System.out.println(
            "KALAN_ENERJI " + kalanEnerji
        );
    }
}