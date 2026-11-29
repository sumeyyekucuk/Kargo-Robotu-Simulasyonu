
package arayuz;

import java.awt.*;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import komut.Komut;
import uygulama.Harita;
import uygulama.Robot;
import uygulama.RobotDurumu;
import simulasyon.Simulasyon;

public class AnaPencere extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color ARKA_PLAN = new Color(57, 16, 32);
    private final Color PANEL_RENGI = new Color(108, 18, 48);
    private final Color YAZI_RENGI = new Color(235, 240, 250);

    private final Harita harita;
    private final Simulasyon simulasyon;
    private final String haritaYolu;
    private final String komutYolu;

     private HaritaPaneli gezegenHaritasi;
    private JTextArea robotBilgileri;
    private JLabel durumYazisi;

    private Timer zamanlayici;
    private boolean sonucYazdirildi = false;

    public AnaPencere(
            Harita harita,
            List<Komut> komutlar,
            String haritaYolu,
            String komutYolu) {

        this.harita = harita;
        this.haritaYolu = haritaYolu;
        this.komutYolu = komutYolu;

        this.simulasyon = new Simulasyon(harita, komutlar);

        setTitle("Gezegen Postacilari");
        setSize(1150, 750);
        setMinimumSize(new Dimension(900, 600));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        arayuzuOlustur();

        // simo zamanı
        zamanlayici = new Timer(1200, e -> adimCalistir());        zamanlayici = new Timer(600, e -> adimCalistir());

        bilgileriGuncelle();
    }

    private void arayuzuOlustur() {

        JPanel anaPanel = new JPanel(new BorderLayout(15, 15));
        anaPanel.setBackground(ARKA_PLAN);
        anaPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // BASLIK
        JPanel baslikPaneli = new JPanel();
        baslikPaneli.setLayout(
            new BoxLayout(baslikPaneli, BoxLayout.Y_AXIS)
        );
        baslikPaneli.setBackground(ARKA_PLAN);

        JLabel baslik = new JLabel("GEZEGEN POSTACILARI");
        baslik.setFont(new Font("Arial", Font.BOLD, 28));
        baslik.setForeground(YAZI_RENGI);

        JLabel altBaslik = new JLabel(
            "Robot Kargo Simulasyonu - Gorev Kontrol Merkezi"
        );
        altBaslik.setForeground(new Color(140, 155, 180));

        baslikPaneli.add(baslik);
        baslikPaneli.add(Box.createVerticalStrut(5));
        baslikPaneli.add(altBaslik);

        anaPanel.add(baslikPaneli, BorderLayout.NORTH);

        // HARITA
        JPanel haritaAlani = new JPanel(new BorderLayout(0, 12));
        haritaAlani.setBackground(PANEL_RENGI);
        haritaAlani.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel haritaBaslik = new JLabel("GEZEGEN HARITASI");
        haritaBaslik.setForeground(YAZI_RENGI);
        haritaBaslik.setFont(new Font("Arial", Font.BOLD, 17));

        haritaAlani.add(haritaBaslik, BorderLayout.NORTH);

        gezegenHaritasi = new HaritaPaneli(harita);
        haritaAlani.add(gezegenHaritasi, BorderLayout.CENTER);

        // SAG BILGI PANELI
        JPanel bilgiPaneli = new JPanel(new BorderLayout(0, 15));
        bilgiPaneli.setBackground(PANEL_RENGI);
        bilgiPaneli.setBorder(new EmptyBorder(15, 15, 15, 15));
        bilgiPaneli.setPreferredSize(new Dimension(280, 0));

        JTextArea zeminRehberi = new JTextArea(
            "ZEMIN REHBERI\n\n" +
            ".   Duz zemin\n" +
            "T   Toz firtinasi\n" +
            "K   Kraterli kaya\n" +
            "~   Metan golu\n" +
            "I   Buz kabugu\n" +
            "X   Engel\n" +
            "H   Teslim rampasi"
        );

        zeminRehberi.setEditable(false);
        zeminRehberi.setFocusable(false);
        zeminRehberi.setBackground(PANEL_RENGI);
        zeminRehberi.setForeground(YAZI_RENGI);
        zeminRehberi.setFont(new Font("Monospaced", Font.PLAIN, 14));

        bilgiPaneli.add(zeminRehberi, BorderLayout.NORTH);

        robotBilgileri = new JTextArea();
        robotBilgileri.setEditable(false);
        robotBilgileri.setFocusable(false);
        robotBilgileri.setBackground(PANEL_RENGI);
        robotBilgileri.setForeground(YAZI_RENGI);
        robotBilgileri.setFont(
            new Font("Monospaced", Font.PLAIN, 13)
        );

        JScrollPane bilgiKaydirma =
            new JScrollPane(robotBilgileri);

        bilgiKaydirma.setBorder(null);
        bilgiKaydirma.getViewport().setBackground(PANEL_RENGI);

        bilgiPaneli.add(bilgiKaydirma, BorderLayout.CENTER);

        // ORTA YERLESIM
        JPanel ortaPanel = new JPanel(new BorderLayout(15, 0));
        ortaPanel.setBackground(ARKA_PLAN);

        ortaPanel.add(haritaAlani, BorderLayout.CENTER);
        ortaPanel.add(bilgiPaneli, BorderLayout.EAST);

        anaPanel.add(ortaPanel, BorderLayout.CENTER);

        // KONTROL DUGMELERI
        JPanel kontrolPaneli =
            new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        kontrolPaneli.setBackground(PANEL_RENGI);

        JButton oynat = butonOlustur("Oynat");
        JButton duraklat = butonOlustur("Duraklat");
        JButton adim = butonOlustur("Adim");
        JButton sifirla = butonOlustur("Sifirla");

        oynat.addActionListener(e -> {

            if (!simulasyon.tamamlandiMi()) {
                zamanlayici.start();
                durumYazisi.setText("Simulasyon calisiyor");
            }
        });

        duraklat.addActionListener(e -> {

            zamanlayici.stop();
            durumYazisi.setText("Duraklatildi");
        });

        adim.addActionListener(e -> {

            zamanlayici.stop();
            adimCalistir();
        });

        sifirla.addActionListener(e -> sifirla());

        kontrolPaneli.add(oynat);
        kontrolPaneli.add(duraklat);
        kontrolPaneli.add(adim);
        kontrolPaneli.add(sifirla);

JLabel hizYazisi = new JLabel("Hiz:");
hizYazisi.setForeground(Color.WHITE);

// Saniyeye gore hiz secimi
JSlider hizCubugu = new JSlider(200, 2200, 1400);

hizCubugu.setBackground(PANEL_RENGI);
hizCubugu.setForeground(Color.WHITE);

hizCubugu.setPreferredSize(
    new Dimension(160, 35)
);

// Sola cekildiginde yavas, saga cekildiginde hizli
hizCubugu.setInverted(true);

// Hiz degistiginde zamanlayiciyi guncelle
hizCubugu.addChangeListener(e -> {

    int yeniHiz = hizCubugu.getValue();

    zamanlayici.setDelay(yeniHiz);
});

kontrolPaneli.add(hizYazisi);
kontrolPaneli.add(hizCubugu);


        durumYazisi = new JLabel("Simulasyon hazir");
        durumYazisi.setForeground(YAZI_RENGI);

        kontrolPaneli.add(durumYazisi);

        anaPanel.add(kontrolPaneli, BorderLayout.SOUTH);

        setContentPane(anaPanel);
    }

    private JButton butonOlustur(String yazi) {

        JButton buton = new JButton(yazi);
        buton.setBackground(new Color(45, 60, 90));
        buton.setForeground(Color.WHITE);
        buton.setFocusPainted(false);
        buton.setFont(new Font("Arial", Font.BOLD, 13));

        return buton;
    }

    // Bir robotun siradaki komutunu uygula
    private void adimCalistir() {

        if (simulasyon.tamamlandiMi()) {
            simulasyonuBitir();
            return;
        }

        simulasyon.sonrakiIslemiYap();

        gezegenHaritasi.haritayiGuncelle();
        bilgileriGuncelle();

        if (simulasyon.tamamlandiMi()) {
            simulasyonuBitir();
        } else {
            durumYazisi.setText("Komut uygulandi");
        }
    }

    // Sag paneli guncelle
    private void bilgileriGuncelle() {

        StringBuilder bilgi = new StringBuilder();

        int teslimSayisi = 0;
        int kalanEnerji = 0;

        bilgi.append("ROBOTLAR\n\n");

        for (Robot robot : harita.getRobotlar()) {

            bilgi.append("R")
                 .append(robot.getNumara())
                 .append(" - ")
                 .append(robot.getGovde().getAd())
                 .append("\n");

            bilgi.append("Enerji: ")
                 .append(robot.getEnerji())
                 .append("\n");

            bilgi.append("Konum: ")
                 .append(robot.getX())
                 .append(", ")
                 .append(robot.getY())
                 .append("\n");

            bilgi.append("Yon: ")
                 .append(robot.getYon().getKod())
                 .append("\n");

            bilgi.append("Durum: ")
                 .append(robot.getDurum().getKod())
                 .append("\n\n");

            kalanEnerji += robot.getEnerji();

            if (robot.getDurum() == RobotDurumu.Teslim_Eden) {
                teslimSayisi++;
            }
        }

        bilgi.append("-----------------------\n");
        bilgi.append("TESLIM: ").append(teslimSayisi);
        bilgi.append("\nKALAN ENERJI: ").append(kalanEnerji);

        robotBilgileri.setText(bilgi.toString());
        robotBilgileri.setCaretPosition(0);
    }

    private void simulasyonuBitir() {

        zamanlayici.stop();
        durumYazisi.setText("Simulasyon tamamlandi");

        if (!sonucYazdirildi) {
            simulasyon.sonuclariYazdir();
            sonucYazdirildi = true;
        }
    }

    private void sifirla() {

        zamanlayici.stop();

        // Dosyalari bastan okuyup yeni simulasyon ac
        boolean basarili = ArayuzMain.dosyalardanAc(
            haritaYolu,
            komutYolu
        );

        if (basarili) {
            dispose();
        }
    }
}
