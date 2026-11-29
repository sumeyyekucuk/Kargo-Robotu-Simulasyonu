
package arayuz;

import java.awt.*;
import javax.swing.*;

import uygulama.Harita;
import uygulama.Robot;
import uygulama.RobotDurumu;

public class HaritaPaneli extends JPanel {

    private final Harita harita;

    public HaritaPaneli(Harita harita) {
        this.harita = harita;
        setBackground(new Color(12, 18, 35));
    }

    public void haritayiGuncelle() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D cizim = (Graphics2D) g.create();

        cizim.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int sutunSayisi = harita.getGenislik();
        int satirSayisi = harita.getYukseklik();

        int hucreBoyutu = Math.min(
            getWidth() / sutunSayisi,
            getHeight() / satirSayisi
        );

        if (hucreBoyutu <= 0) {
            cizim.dispose();
            return;
        }

        int baslangicX =
            (getWidth() - sutunSayisi * hucreBoyutu) / 2;

        int baslangicY =
            (getHeight() - satirSayisi * hucreBoyutu) / 2;

        // ONCE ZEMINLERI CIZ
        for (int y = 0; y < satirSayisi; y++) {

            for (int x = 0; x < sutunSayisi; x++) {

                char sembol =
                    harita.getZemin(x, y).getSembol();

                int px = baslangicX + x * hucreBoyutu;
                int py = baslangicY + y * hucreBoyutu;

                cizim.setColor(renkBelirle(sembol));

                cizim.fillRoundRect(
                    px + 2,
                    py + 2,
                    Math.max(1, hucreBoyutu - 4),
                    Math.max(1, hucreBoyutu - 4),
                    6, 6
                );

                if (sembol == '.') {
                    continue;
                }

                cizim.setColor(Color.WHITE);

                int yaziBoyutu = Math.max(
                    10, Math.min(22, hucreBoyutu / 2)
                );

                cizim.setFont(new Font(
                    "Arial", Font.BOLD, yaziBoyutu
                ));

                String yazi = String.valueOf(sembol);
                FontMetrics fm = cizim.getFontMetrics();

                int yaziX = px +
                    (hucreBoyutu - fm.stringWidth(yazi)) / 2;

                int yaziY = py +
                    (hucreBoyutu + fm.getAscent()
                    - fm.getDescent()) / 2;

                if (sembol == 'B') {

                    karaDelikCiz(cizim, px, py, hucreBoyutu);

                } else {

                    cizim.drawString(yazi, yaziX, yaziY);
                }
            }
        }

        // SONRA GERCEK ROBOTLARI CIZ
        for (Robot robot : harita.getRobotlar()) {

            // Teslim edilen robot haritadan kalkar
            if (robot.getDurum()
                    == RobotDurumu.Teslim_Eden) {
                continue;
            }

            int x = robot.getX();
            int y = robot.getY();

            if (!harita.sinirIcindeMi(x, y)) {
                continue;
            }

            int px = baslangicX + x * hucreBoyutu;
            int py = baslangicY + y * hucreBoyutu;

            int dx = robot.getYon().getDx();
            int dy = robot.getYon().getDy();

            String yon = "E";

            if (dx == -1) {
                yon = "W";
            } else if (dy == -1) {
                yon = "N";
            } else if (dy == 1) {
                yon = "S";
            }
            RobotCizici.ciz(
            	    cizim,
            	    robot.getNumara(),
            	    robot.getGovde().getAd(),
            	    px,
            	    py,
            	    hucreBoyutu,
            	    yon
            	);
        }

        cizim.dispose();
    }

private void karaDelikCiz(
        Graphics2D g,
        int px,
        int py,
        int boyut) {

    int merkezX = px + boyut / 2;
    int merkezY = py + boyut / 2;

    int cap = Math.max(8, boyut * 3 / 5);

    // Karadeligin etrafindaki halka
    g.setColor(new Color(220, 145, 60));
    g.setStroke(new BasicStroke(
        Math.max(1f, boyut / 18f)
    ));

    g.drawOval(
        merkezX - cap / 2,
        merkezY - cap / 3,
        cap,
        cap * 2 / 3
    );

    // Ic halka
    g.setColor(new Color(255, 205, 110));

    g.setStroke(new BasicStroke(
        Math.max(1f, boyut / 35f)
    ));

    int icCap = cap * 4 / 5;

    g.drawOval(
        merkezX - icCap / 2,
        merkezY - icCap / 3,
        icCap,
        icCap * 2 / 3
    );

    // Siyah merkez
    int merkezCap = cap / 2;

    g.setColor(Color.BLACK);

    g.fillOval(
        merkezX - merkezCap / 2,
        merkezY - merkezCap / 2,
        merkezCap,
        merkezCap
    );
}


    private Color renkBelirle(char zemin) {

        switch (zemin) {

            case '.':
                return new Color(48, 59, 83);

            case 'T':
                return new Color(179, 122, 66);

            case 'K':
                return new Color(102, 106, 120);

            case '~':
                return new Color(22, 125, 156);

            case 'I':
                return new Color(160, 217, 241);

            case 'X':
                return new Color(17, 24, 39);

            case 'H':
                return new Color(229, 161, 61);
            case 'B':
                return Color.BLACK;

            default:
                return new Color(48, 59, 83);
        }
    }
}
