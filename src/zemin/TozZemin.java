package zemin;

import uygulama.*;

public class TozZemin extends Zemin {

	public TozZemin() {
		super('T');
	}

	@Override
	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {

		int maliyet = robot.getGovde().getTozMaliyeti();

		return robot.getGovde().getTozDavranisi().uygula(hedefX, hedefY, maliyet);
	}

}
