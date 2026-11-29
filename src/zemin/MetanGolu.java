package zemin;

import sabitler.Sabitler;
import uygulama.*;

public class MetanGolu extends Zemin {
	public MetanGolu() {
		super('~');
	}

	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {

		if (!robot.getGovde().goleGirebilir()) {
			return HareketSonucu.engel();

		}
		return HareketSonucu.hareket(hedefX, hedefY, Sabitler.HAVALI_GOL);

	}

	@Override
	public boolean iniseUygunMu() {
		return false;
	}

}
