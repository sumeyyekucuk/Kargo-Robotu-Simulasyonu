package zemin;

import uygulama.HareketSonucu;
import uygulama.Harita;

import uygulama.Robot;

public class BuzZemin extends Zemin {
	public BuzZemin() {
		super('I');
	}

	@Override

	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {

		int maliyet = robot.getGovde().getBuzMaliyeti();

		return robot.getGovde().getBuzDavranisi().uygula(robot, harita, hedefX, hedefY, maliyet);
	}

	@Override
	public boolean kayganMi() {
		return true;
	}

}
