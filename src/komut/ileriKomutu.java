package komut;
import uygulama.Robot;
import uygulama.Harita;

public class ileriKomutu implements Komut{
	
	private final int adimSayisi;
	
	public ileriKomutu (int adimSayisi) {
		this.adimSayisi = adimSayisi;
	}

	@Override
	public void uygula(Robot robot, Harita harita) {
		robot.ilerle(adimSayisi, harita);
		
	}

}
