package komut;
import uygulama.Harita;
import uygulama.Robot;

public class SolKomutu implements Komut {

	@Override
	public void uygula(Robot robot, Harita harita) {
		robot.solaDon();
		
	}

}
