package zemin;

import uygulama.HareketSonucu;
import uygulama.Harita;
import uygulama.Robot;

public class DuzZemin extends Zemin {

	public DuzZemin() {
		super('.');
	}

	@Override
	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {
		int maliyet = robot.getGovde().getDuzMaliyeti();
		return HareketSonucu.hareket(hedefX, hedefY, maliyet);
	}
}
