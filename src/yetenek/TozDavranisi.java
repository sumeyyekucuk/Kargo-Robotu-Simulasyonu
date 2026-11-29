package yetenek;

import uygulama.HareketSonucu;

public enum TozDavranisi {

	NORMAL {

		@Override
		public HareketSonucu uygula(int x, int y, int maliyet) {

			return HareketSonucu.hareket(x, y, maliyet);
		}
	},

	SAVRULAN {

		@Override
		public HareketSonucu uygula(int x, int y, int maliyet) {

			return HareketSonucu.savrulma(maliyet);
		}
	};

	public abstract HareketSonucu uygula(int x, int y, int maliyet);
}