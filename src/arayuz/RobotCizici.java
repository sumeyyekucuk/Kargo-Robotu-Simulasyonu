package arayuz;

import java.awt.*;

public class RobotCizici {

	private static void yercekimiKalkanliCiz(Graphics2D g, int x, int y, int kenar) {

		int merkezX = x + kenar / 2;
		int merkezY = y + kenar / 2;

		// Koruyucu kalkan halkasi
		g.setColor(new Color(55, 228, 208));

		g.setStroke(new BasicStroke(Math.max(1f, kenar / 18f)));

		g.drawOval(x + 3, y + 3, kenar - 6, kenar - 6);

		// Robot govdesi
		g.setColor(new Color(30, 135, 155));

		g.fillRoundRect(x + kenar / 4, y + kenar / 4, kenar / 2, kenar / 2, 8, 8);

		// Robot gozleri
		g.setColor(Color.WHITE);

		int gozBoyutu = Math.max(2, kenar / 12);

		g.fillOval(merkezX - kenar / 7, merkezY - kenar / 12, gozBoyutu, gozBoyutu);

		g.fillOval(merkezX + kenar / 12, merkezY - kenar / 12, gozBoyutu, gozBoyutu);
	}

	public static void ciz(Graphics2D g, int robotNo, String govdeAdi, int px, int py, int boyut, String yon) {

		int kenar = Math.max(18, boyut - 12);
		int x = px + (boyut - kenar) / 2;
		int y = py + (boyut - kenar) / 2;

		// Robotun ana govdesi
		g.setColor(robotRengi(govdeAdi));
		g.fillRoundRect(x, y, kenar, kenar, 12, 12);

		// Cerceve
		g.setColor(Color.WHITE);
		g.setStroke(new BasicStroke(2));
		g.drawRoundRect(x, y, kenar, kenar, 12, 12);

		// Govde tipine gore ikon
		if (govdeAdi.equalsIgnoreCase("KIZAKLI")) {
			kizakliCiz(g, x, y, kenar);
		} else if (govdeAdi.equalsIgnoreCase("PALETLI")) {
			paletliCiz(g, x, y, kenar);
		} else if (govdeAdi.equalsIgnoreCase("HAVALI")) {
			havaliCiz(g, x, y, kenar);
		} else if (govdeAdi.equalsIgnoreCase("SICRAYAN")) {
			sicrayanCiz(g, x, y, kenar);
		} else if (govdeAdi.equalsIgnoreCase("YERCEKIMI_KALKANLI")) {

			yercekimiKalkanliCiz(g, x, y, kenar);

		} else {

			ozelRobotCiz(g, x, y, kenar);
		}
		// Kucuk numara rozeti
		numaraRozetiCiz(g, robotNo, x, y, kenar);

		// Yon gostergesi
		yonGostergesiCiz(g, yon, px, py, boyut, kenar);
	}

	private static Color robotRengi(String govdeAdi) {

		if (govdeAdi.equalsIgnoreCase("KIZAKLI")) {
			return new Color(90, 180, 255);
		} else if (govdeAdi.equalsIgnoreCase("PALETLI")) {
			return new Color(110, 110, 120);
		} else if (govdeAdi.equalsIgnoreCase("HAVALI")) {
			return new Color(120, 80, 220);
		} else if (govdeAdi.equalsIgnoreCase("SICRAYAN")) {
			return new Color(70, 190, 110);
		} else if (govdeAdi.equalsIgnoreCase("YERCEKIMI_KALKANLI")) {
			return new Color(20, 95, 105);
		} else {
			return new Color(220, 90, 90);
		}
	}

	private static void kizakliCiz(Graphics2D g, int x, int y, int kenar) {

		g.setColor(Color.WHITE);

		// Ust govde
		g.fillRoundRect(x + kenar / 4, y + kenar / 4, kenar / 2, kenar / 3, 8, 8);

		// Kizak ayaklari
		g.setStroke(new BasicStroke(2));
		g.drawLine(x + kenar / 4, y + kenar * 3 / 4, x + kenar * 3 / 4, y + kenar * 3 / 4);
		g.drawLine(x + kenar / 4, y + kenar * 3 / 4 - 4, x + kenar * 3 / 4, y + kenar * 3 / 4 - 4);

		// On kavis
		g.drawArc(x + kenar * 3 / 4 - 4, y + kenar * 3 / 4 - 10, 12, 12, 270, 180);
	}

	private static void paletliCiz(Graphics2D g, int x, int y, int kenar) {

		// Orta govde
		g.setColor(Color.WHITE);
		g.fillRoundRect(x + kenar / 4, y + kenar / 3, kenar / 2, kenar / 3, 8, 8);

		// Sol palet
		g.setColor(new Color(40, 40, 40));
		g.fillRoundRect(x + 4, y + kenar / 4, kenar / 5, kenar / 2, 8, 8);

		// Sag palet
		g.fillRoundRect(x + kenar - kenar / 5 - 4, y + kenar / 4, kenar / 5, kenar / 2, 8, 8);

		// Palet cizgileri
		g.setColor(Color.LIGHT_GRAY);
		for (int i = 0; i < 4; i++) {
			int yy = y + kenar / 4 + 4 + i * (kenar / 8);
			g.drawLine(x + 6, yy, x + kenar / 5, yy);
			g.drawLine(x + kenar - kenar / 5, yy, x + kenar - 6, yy);
		}
	}

	private static void havaliCiz(Graphics2D g, int x, int y, int kenar) {

		// Govde
		g.setColor(Color.WHITE);
		g.fillOval(x + kenar / 4, y + kenar / 3, kenar / 2, kenar / 3);

		// Ust pervane diregi
		g.setStroke(new BasicStroke(2));
		g.drawLine(x + kenar / 2, y + kenar / 4, x + kenar / 2, y + kenar / 3);

		// Pervane
		g.drawLine(x + kenar / 3, y + kenar / 4, x + kenar * 2 / 3, y + kenar / 4);
		g.drawLine(x + kenar / 2, y + kenar / 6, x + kenar / 2, y + kenar / 3);

		// Hover halkasi
		g.setColor(new Color(200, 230, 255));
		g.drawArc(x + kenar / 4, y + kenar * 2 / 3, kenar / 2, kenar / 6, 0, 180);
	}

	private static void sicrayanCiz(Graphics2D g, int x, int y, int kenar) {

		g.setColor(Color.WHITE);

		// Ust govde
		g.fillRoundRect(x + kenar / 3, y + kenar / 5, kenar / 3, kenar / 3, 8, 8);

		// Yay
		g.setStroke(new BasicStroke(2));

		int altX = x + kenar / 2;
		int basY = y + kenar / 2;

		g.drawLine(altX - 8, basY, altX + 8, basY + 6);
		g.drawLine(altX + 8, basY + 6, altX - 8, basY + 12);
		g.drawLine(altX - 8, basY + 12, altX + 8, basY + 18);
		g.drawLine(altX + 8, basY + 18, altX - 8, basY + 24);
	}

	private static void ozelRobotCiz(Graphics2D g, int x, int y, int kenar) {

		g.setColor(Color.WHITE);

		g.fillOval(x + kenar / 4, y + kenar / 4, kenar / 2, kenar / 2);

		g.drawLine(x + kenar / 2, y + kenar / 8, x + kenar / 2, y + kenar * 7 / 8);
	}

	private static void numaraRozetiCiz(Graphics2D g, int robotNo, int x, int y, int kenar) {

		int rozetBoyut = Math.max(14, kenar / 4);

		g.setColor(new Color(20, 20, 25));
		g.fillOval(x + kenar - rozetBoyut, y, rozetBoyut, rozetBoyut);

		g.setColor(Color.WHITE);
		g.drawOval(x + kenar - rozetBoyut, y, rozetBoyut, rozetBoyut);

		String yazi = String.valueOf(robotNo);
		g.setFont(new Font("Arial", Font.BOLD, Math.max(9, rozetBoyut / 2)));
		FontMetrics fm = g.getFontMetrics();

		int yaziX = x + kenar - rozetBoyut + (rozetBoyut - fm.stringWidth(yazi)) / 2;

		int yaziY = y + (rozetBoyut + fm.getAscent() - fm.getDescent()) / 2;

		g.drawString(yazi, yaziX, yaziY);
	}

	private static void yonGostergesiCiz(Graphics2D g, String yon, int px, int py, int boyut, int kenar) {

		int ortaX = px + boyut / 2;
		int ortaY = py + boyut / 2;

		g.setColor(new Color(255, 245, 120));

		int okX = ortaX;
		int okY = ortaY;

		if (yon.equals("E")) {
			okX += kenar / 3;
		} else if (yon.equals("W")) {
			okX -= kenar / 3;
		} else if (yon.equals("N")) {
			okY -= kenar / 3;
		} else if (yon.equals("S")) {
			okY += kenar / 3;
		}

		g.fillOval(okX - 4, okY - 4, 8, 8);
	}
}