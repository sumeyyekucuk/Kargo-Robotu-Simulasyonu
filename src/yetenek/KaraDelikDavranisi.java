package yetenek;

import uygulama.HareketSonucu;
import sabitler.Sabitler;

public enum KaraDelikDavranisi {
	NORMAL {

		@Override
		public HareketSonucu uygula(int hedefX, int hedefY) {

			return HareketSonucu.savrulma(Sabitler.KARA_DELIK_NORMAL_MALIYETI);
		}
	},

	KORUMALI {

		@Override
		public HareketSonucu uygula(int hedefX, int hedefY) {

			return HareketSonucu.hareket(hedefX, hedefY, Sabitler.KARA_DELIK_KALKANLI_MALIYETI);
		}
	};

	public abstract HareketSonucu uygula(int hedefX, int hedefY);

}
