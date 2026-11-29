package zemin;

import uygulama.*;

public class KayaZemini extends Zemin {

	public KayaZemini() {
		super('K');
	}

	@Override
	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {
		int maliyet = robot.getGovde().getKayaMaliyeti();
		return robot.getGovde().getKayaDavranisi().uygula(robot, harita, hedefX, hedefY, maliyet);

	}

	@Override
	public boolean iniseUygunMu() {
		return false;
	}
}
