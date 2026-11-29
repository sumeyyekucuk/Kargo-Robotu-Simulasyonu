package dosya;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import uret.GovdeUret;
import uret.ZeminUret;

import RobotGovdesi.Govde;

import uygulama.Robot;
import uygulama.Harita;

public class HaritaOkuma {

    public Harita oku(String dosyaYolu)
            throws IOException, DosyaHatasi {

        int genislik = 0;
        int yukseklik = 0;
        int enerji = 0;

        int asama = 0;
        int satirNo = 0;
        int haritaSatiri = 0;

        Harita harita = null;

        Map<Integer, Govde> govdeler =
            new TreeMap<>();

        Map<Integer, int[]> konumlar =
            new HashMap<>();

        try (BufferedReader okuyucu =
                new BufferedReader(
                    new FileReader(dosyaYolu))) {

            String satir;

            while ((satir = okuyucu.readLine())
                    != null) {

                satirNo++;
                satir = satir.trim();

                // Boş satırları ve yorumları atla.
                if (satir.isEmpty() || satir.startsWith("#")) {
                    continue;
                }

                String[] parcalar =satir.split("\\s+");

                // AŞAMA 0: BOYUT
                if (asama == 0) {

                    if (!parcalar[0].equals("BOYUT")  || parcalar.length != 3) {

                        throw new DosyaHatasi(
                            dosyaYolu, satirNo,
                            "BOYUT genislik yukseklik bekleniyor"
                        );
                    }

                    genislik = sayiOku(  parcalar[1], dosyaYolu, satirNo
                    );

                    yukseklik = sayiOku(
                        parcalar[2], dosyaYolu, satirNo
                    );

                    if (genislik <= 0 || yukseklik <= 0) {
                        throw new DosyaHatasi(
                            dosyaYolu, satirNo,
                            "Boyutlar pozitif olmali"
                        );
                    }

                    asama = 1;
                    continue;
                }

                // AŞAMA 1: ENERJI
                if (asama == 1) {

                    if (!parcalar[0].equals("ENERJI")
                            || parcalar.length != 2) {

                        throw new DosyaHatasi(
                            dosyaYolu, satirNo,
                            "ENERJI degeri bekleniyor"
                        );
                    }

                    enerji = sayiOku(
                        parcalar[1], dosyaYolu, satirNo
                    );

                    if (enerji < 0) {
                        throw new DosyaHatasi(
                            dosyaYolu, satirNo,
                            "Enerji negatif olamaz"
                        );
                    }

                    asama = 2;
                    continue;
                }

                // AŞAMA 2: ROBOT ve HARITA
                if (asama == 2) {

                    if (parcalar[0].equals("ROBOT")) {

                        if (parcalar.length != 3) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "ROBOT numara govde bekleniyor"
                            );
                        }

                        int numara = sayiOku(
                            parcalar[1],
                            dosyaYolu,
                            satirNo
                        );

                        if (numara < 1 || numara > 9) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "Robot numarasi 1-9 olmali"
                            );
                        }

                        if (govdeler.containsKey(numara)) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "Tekrar eden robot numarasi"
                            );
                        }

                        String govdeAdi = parcalar[2];

                        if (!GovdeUret.varMi(govdeAdi)) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "Bilinmeyen govde: " + govdeAdi
                            );
                        }

                        govdeler.put(
                            numara,
                            GovdeUret.olustur(govdeAdi)
                        );

                        continue;
                    }

                    if (satir.equals("HARITA")) {

                        if (govdeler.isEmpty()) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "Robot tanimi bulunamadi"
                            );
                        }

                        harita = new Harita(
                            genislik, yukseklik
                        );

                        asama = 3;
                        continue;
                    }

                    throw new DosyaHatasi(
                        dosyaYolu, satirNo,
                        "ROBOT veya HARITA bekleniyor"
                    );
                }

                // AŞAMA 3: HARİTA HÜCRELERİ
                if (haritaSatiri >= yukseklik) {

                    throw new DosyaHatasi(
                        dosyaYolu, satirNo,
                        "Fazla harita satiri"
                    );
                }

                if (satir.length() != genislik) {

                    throw new DosyaHatasi(
                        dosyaYolu, satirNo,
                        "Harita satirinin uzunlugu hatali"
                    );
                }

                for (int x = 0; x < genislik; x++) {

                    char sembol = satir.charAt(x);

                    if (sembol >= '1' && sembol <= '9') {

                        int numara = sembol - '0';

                        if (!govdeler.containsKey(numara)) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "Tanimsiz robot: " + numara
                            );
                        }

                        if (konumlar.containsKey(numara)) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "Robot birden fazla yerde: "
                                + numara
                            );
                        }

                        konumlar.put(
                            numara,
                            new int[] {x, haritaSatiri}
                        );

                        // Robotun başlangıç zemini düzdür.
                        harita.zeminEkle(
                            x,
                            haritaSatiri,
                            ZeminUret.olustur('.')
                        );

                    } else {

                        if (!ZeminUret.varMi(sembol)) {
                            throw new DosyaHatasi(
                                dosyaYolu, satirNo,
                                "Gecersiz zemin: " + sembol
                            );
                        }

                        harita.zeminEkle(
                            x,
                            haritaSatiri,
                            ZeminUret.olustur(sembol)
                        );
                    }
                }

                haritaSatiri++;
            }
        }

        // DOSYA SONU KONTROLLERİ

        if (asama != 3) {
            throw new DosyaHatasi(
                dosyaYolu, satirNo,
                "Eksik dosya basligi veya HARITA"
            );
        }

        if (haritaSatiri != yukseklik) {
            throw new DosyaHatasi(
                dosyaYolu, satirNo,
                "Eksik harita satiri"
            );
        }

        for (Integer numara : govdeler.keySet()) {

            if (!konumlar.containsKey(numara)) {

                throw new DosyaHatasi(
                    dosyaYolu, satirNo,
                    "Robotun baslangic hucresi yok: "
                    + numara
                );
            }

            int[] konum = konumlar.get(numara);

            Robot robot = new Robot(
                numara,
                govdeler.get(numara),
                konum[0],
                konum[1],
                enerji
            );

            harita.robotEkle(robot);
        }

        return harita;
    }

    private int sayiOku(
            String metin,
            String dosyaYolu,
            int satirNo) throws DosyaHatasi {

        try {
            return Integer.parseInt(metin);

        } catch (NumberFormatException e) {

            throw new DosyaHatasi(
                dosyaYolu, satirNo,
                "Gecersiz tam sayi: " + metin
            );
        }
    }
}