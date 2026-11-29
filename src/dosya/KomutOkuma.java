package dosya;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

import komut.Komut;
import komut.ileriKomutu;
import komut.SagKomutu;
import komut.SolKomutu;

import sabitler.Sabitler;

public class KomutOkuma {

    public List<Komut> oku(String dosyaYolu)
            throws IOException, DosyaHatasi {

        List<Komut> komutlar = new ArrayList<>();

        try (BufferedReader okuyucu =
                new BufferedReader(
                    new FileReader(dosyaYolu))) {

            String satir;
            int satirNo = 0;

            while ((satir = okuyucu.readLine())
                    != null) {

                satirNo++;

                // # işaretinden sonrasını kaldır.
                int yorum = satir.indexOf('#');

                if (yorum != -1) {
                    satir = satir.substring(0, yorum);
                }

                satir = satir.trim();

                if (satir.isEmpty()) {
                    continue;
                }

                String[] parcalar =
                    satir.split("\\s+");

                if (parcalar[0].equals("ILERI")) {

                    if (parcalar.length != 2) {
                        throw new DosyaHatasi( dosyaYolu, satirNo,
                            "ILERI bir adim sayisi almali"
                        );
                    }

                    int adim;

                    try {
                        adim = Integer.parseInt(  parcalar[1]
                        );
                    } catch (NumberFormatException e) {
                        throw new DosyaHatasi(  dosyaYolu, satirNo,
                            "Adim sayisi tam sayi olmali"
                        );
                    }

                    if (adim < Sabitler.MIN_ADIM
                            || adim > Sabitler.MAX_ADIM) {

                        throw new DosyaHatasi(
                            dosyaYolu, satirNo,
                            "Adim sayisi 1-99 arasinda olmali"
                        );
                    }

                    komutlar.add(
                        new ileriKomutu(adim)
                    );

                } else if (
                        parcalar[0].equals("SAG")
                        && parcalar.length == 1) {

                    komutlar.add(new SagKomutu());

                } else if (
                        parcalar[0].equals("SOL")
                        && parcalar.length == 1) {

                    komutlar.add(new SolKomutu());

                } else {

                    throw new DosyaHatasi(
                        dosyaYolu, satirNo,
                        "Bilinmeyen veya hatali komut"
                    );
                }
            }
        }

        return komutlar;
    }
}