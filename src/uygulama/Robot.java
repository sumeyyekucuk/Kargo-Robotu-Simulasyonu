package uygulama;

import RobotGovdesi.Govde;

import zemin.Zemin;
import sabitler.Sabitler;

public class Robot {

	private final int numara;
	private final Govde govde;

	private int x;
	private int y;
	private int enerji;

	private Yon yon;
	private RobotDurumu durum;

	public Robot(int numara, Govde govde, int x, int y, int enerji) {

		if (numara < 1 || numara > 9) {
			throw new IllegalArgumentException("Robot numarasi 1-9 olmali");
		}

		if (govde == null || enerji < 0) {
			throw new IllegalArgumentException("Gecersiz robot bilgisi");
		}

		this.numara = numara;
		this.govde = govde;

		this.x = x;
		this.y = y;
		this.enerji = enerji;

		this.yon = Sabitler.BASLANGIC_YONU;
		this.durum = RobotDurumu.Aktif;
	}

	public int getNumara() {
		return numara;
	}

	public Govde getGovde() {
		return govde;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getEnerji() {
		return enerji;
	}

	public Yon getYon() {
		return yon;
	}

	public RobotDurumu getDurum() {
		return durum;
	}

	public boolean aktifMi() {
		return durum == RobotDurumu.Aktif;
	}

	public void sagaDon() {

		if (!aktifMi()) {
			return;
		}

		yon = yon.sagaDon();
	}

	public void solaDon() {

		if (!aktifMi()) {
			return;
		}

		yon = yon.solaDon();
	}

	public void ilerle(int adimSayisi, Harita harita) {

		if (!aktifMi()) {
			return;
		}

		for (int adim = 0; adim < adimSayisi; adim++) {

			int hedefX = x + yon.getDx();
			int hedefY = y + yon.getDy();

			// Harita dışına çıkılamaz.
			if (!harita.sinirIcindeMi(hedefX, hedefY)) {
				break;
			}

			// Başka robot bulunan hücreye girilemez.
			if (harita.robotVarMi(hedefX, hedefY)) {
				break;
			}

			// Zeminin polimorfik davranışını çağır.
			Zemin hedefZemin = harita.getZemin(hedefX, hedefY);

			HareketSonucu sonuc = hedefZemin.etkiles(this, harita, hedefX, hedefY);

			// Enerji yetmiyorsa hareket gerçekleşmez.
			if (enerji < sonuc.getMaliyet()) {

				durum = RobotDurumu.Enerjisiz;
				break;
			}

			enerji -= sonuc.getMaliyet();

			// Konumu yalnızca robot değiştirir.
			if (sonuc.hareketVarMi()) {

				x = sonuc.getHedefX();
				y = sonuc.getHedefY();

				Zemin varilanZemin = harita.getZemin(x, y);

				if (varilanZemin.teslimRampasiMi()) {

					durum = RobotDurumu.Teslim_Eden;
					break;
				}
			}

			// Savrulma veya engel varsa
			// mevcut ILERI komutunu durdur.
			if (!sonuc.devamEtsinMi()) {
				break;
			}
		}
	}

	public String sonucSatiri() {

		return "ROBOT " + numara + " " + govde.getAd() + " KONUM " + x + " " + y + " YON " + yon.getKod() + " ENERJI "
				+ enerji + " DURUM " + durum.getKod();
	}
}