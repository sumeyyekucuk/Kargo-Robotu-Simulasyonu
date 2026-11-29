package zemin;

import uygulama.*;
import sabitler.Sabitler;

public class TeslimRampasi extends Zemin {
	public TeslimRampasi() {
		super('H');
	}

	@Override
	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {
		return HareketSonucu.hareket(hedefX, hedefY, Sabitler.RAMPA_MALIYETI);

	}

	@Override
	public boolean teslimRampasiMi() {
		return true;
	}

}
