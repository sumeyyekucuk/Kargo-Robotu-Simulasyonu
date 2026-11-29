package komut;

import uygulama.Robot;
import uygulama.Harita;

public class SagKomutu implements Komut {

	
	
	@Override
	public void uygula(Robot robot, Harita harita) {
		robot.sagaDon();
		
	}

}
