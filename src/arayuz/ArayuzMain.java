
package arayuz;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import dosya.DosyaHatasi;
import dosya.HaritaOkuma;
import dosya.KomutOkuma;

import komut.Komut;
import uygulama.Harita;

public class ArayuzMain {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFileChooser secici = new JFileChooser();

            secici.setDialogTitle("Harita dosyasini sec");

            if (secici.showOpenDialog(null)
                    != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File haritaDosyasi = secici.getSelectedFile();

            secici.setDialogTitle("Komut dosyasini sec");

            if (secici.showOpenDialog(null)
                    != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File komutDosyasi = secici.getSelectedFile();

            dosyalardanAc(
                haritaDosyasi.getAbsolutePath(),
                komutDosyasi.getAbsolutePath()
            );
        });
    }

    public static boolean dosyalardanAc(
            String haritaYolu,
            String komutYolu) {

        try {

            HaritaOkuma haritaOkuyucu =
                    new HaritaOkuma();

            KomutOkuma komutOkuyucu =
                    new KomutOkuma();

            Harita harita =
                    haritaOkuyucu.oku(haritaYolu);

            List<Komut> komutlar =
                    komutOkuyucu.oku(komutYolu);

            AnaPencere pencere = new AnaPencere(
                harita,
                komutlar,
                haritaYolu,
                komutYolu
            );
            

            pencere.setVisible(true);
            return true;

        } catch (DosyaHatasi | IOException hata) {

            JOptionPane.showMessageDialog(
                null,
                hata.getMessage(),
                "Dosya Hatasi",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException hata) {

            JOptionPane.showMessageDialog(
                null,
                hata.getMessage(),
                "Gecersiz Veri",
                JOptionPane.ERROR_MESSAGE
            );
        }

        return false;
    }
}
