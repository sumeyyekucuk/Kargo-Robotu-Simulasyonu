package main;

import java.io.IOException;
import java.util.List;

import dosya.DosyaHatasi;
import dosya.HaritaOkuma;
import dosya.KomutOkuma;

import komut.Komut;

import uygulama.Harita;

import simulasyon.Simulasyon;

public class Main {

    public static void main(String[] args) {

        if (args.length != 2) {

            System.err.println(
                "Kullanim: java uygulama.Main "
                + "harita.txt komutlar.txt"
            );

            return;
        }

        try {

            HaritaOkuma haritaOkuyucu =
                new HaritaOkuma();

            Harita harita =
                haritaOkuyucu.oku(args[0]);

            KomutOkuma komutOkuma =
                new KomutOkuma();

            List<Komut> komutlar =
                komutOkuma.oku(args[1]);

            Simulasyon simulasyon =
                new Simulasyon(
                    harita, komutlar
                );

            simulasyon.calistir();

            simulasyon.sonuclariYazdir();

        } catch (DosyaHatasi e) {

            System.err.println(
                "DOSYA HATASI: " + e.getMessage()
            );

        } catch (IOException e) {

            System.err.println(
                "DOSYA OKUMA HATASI: "
                + e.getMessage()
            );
        }
    }
}