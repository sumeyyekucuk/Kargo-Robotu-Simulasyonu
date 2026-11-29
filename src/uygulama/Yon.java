
package uygulama;

public enum Yon {

	Dogu(1, 0, "E"), Guney(0, 1, "S"), Bati(-1, 0, "W"), Kuzey(0, -1, "N");

	private final int dx;
	private final int dy;
	private final String kod;

	private Yon(int dx, int dy, String kod) {
		this.dx = dx;
		this.dy = dy;
		this.kod = kod;
	}

	public int getDx() {
		return dx;
	}

	public int getDy() {
		return dy;
	}

	public String getKod() {
		return kod;
	}

	public Yon sagaDon() {

		Yon[] yonler = values();

		int yeniIndex = (ordinal() + 1) % yonler.length;

		return yonler[yeniIndex];
	}

	public Yon solaDon() {

		Yon[] yonler = values();

		int yeniIndex = (ordinal() + yonler.length - 1) % yonler.length;

		return yonler[yeniIndex];
	}
}
