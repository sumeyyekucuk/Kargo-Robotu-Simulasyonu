package RobotGovdesi;

import yetenek.TozDavranisi;
import yetenek.KaraDelikDavranisi;
import yetenek.KayaDavranisi;
import yetenek.BuzDavranisi;

public abstract class Govde {

	private final String ad;

	private final int duzMaliyeti;
	private final int tozMaliyeti;
	private final int kayaMaliyeti;
	private final int buzMaliyeti;

	protected Govde(String ad, int duzMaliyeti, int tozMaliyeti, int kayaMaliyeti, int buzMaliyeti) {

		this.ad = ad;
		this.duzMaliyeti = duzMaliyeti;
		this.tozMaliyeti = tozMaliyeti;
		this.kayaMaliyeti = kayaMaliyeti;
		this.buzMaliyeti = buzMaliyeti;
	}

	public String getAd() {
		return ad;
	}

	public int getDuzMaliyeti() {
		return duzMaliyeti;
	}

	public int getTozMaliyeti() {
		return tozMaliyeti;
	}

	public int getKayaMaliyeti() {
		return kayaMaliyeti;
	}

	public int getBuzMaliyeti() {
		return buzMaliyeti;
	}

	// Varsayılan yetenek davranışları

	public TozDavranisi getTozDavranisi() {
		return TozDavranisi.NORMAL;
	}

	public KayaDavranisi getKayaDavranisi() {
		return KayaDavranisi.NORMAL;
	}

	public BuzDavranisi getBuzDavranisi() {
		return BuzDavranisi.NORMAL;
	}

	public boolean goleGirebilir() {
		return false;
	}

	public KaraDelikDavranisi getKaraDelikDavranisi() {
		return KaraDelikDavranisi.NORMAL;
	}
}