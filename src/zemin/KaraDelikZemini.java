package zemin;

import uygulama.*;

public class KaraDelikZemini extends Zemin {

	public KaraDelikZemini() {
		super('B');
	}

	@Override

	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {

		return robot.getGovde().getKaraDelikDavranisi().uygula(hedefX, hedefY);
	}

	@Override
	public boolean iniseUygunMu() {
		return false;
	}
}
