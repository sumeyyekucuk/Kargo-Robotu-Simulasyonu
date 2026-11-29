package uygulama;

public enum RobotDurumu {

	Aktif("AKTIF"), Teslim_Eden("TESLIM"), Enerjisiz("ENERJISIZ");

	private final String kod;

	private RobotDurumu(String kod) {
		this.kod = kod;
	}

	public String getKod() {
		return kod;
	}
}
