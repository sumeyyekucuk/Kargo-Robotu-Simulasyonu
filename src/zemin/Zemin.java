package zemin;

import uygulama.HareketSonucu;
import uygulama.Harita;
import uygulama.Robot;

public abstract class Zemin {
	private final char sembol;

	public Zemin(char sembol) {
		this.sembol = sembol;

	}

	public char getSembol() {
		return sembol;
	}

	public boolean iniseUygunMu() {
		return true;
	}

	public boolean kayganMi() {
		return false;
	}

	public boolean teslimRampasiMi() {
		return false;
	}

	public abstract HareketSonucu etkiles(Robot robot, Harita harita, int hedefX, int hedefY);
}
