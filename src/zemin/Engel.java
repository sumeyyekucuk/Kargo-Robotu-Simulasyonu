package zemin;

import uygulama.*;

public class Engel extends Zemin {
	public Engel() {
		super('X');
	}

	@Override
	public HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY) {
		return HareketSonucu.engel();

	}

	@Override
	public boolean iniseUygunMu() {
		return false;
	}

}
