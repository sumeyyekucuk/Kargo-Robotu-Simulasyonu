package sabitler;

import uygulama.Yon;

public final class Sabitler {
	
	private Sabitler() {
		
	}
	
	// Genel kurallar
    public static final Yon BASLANGIC_YONU = Yon.Dogu;
    public static final int RAMPA_MALIYETI = 1;

    // Paletli robot
    public static final int PALETLI_DUZ = 1;
    public static final int PALETLI_TOZ = 2;
    public static final int PALETLI_KAYA = 3;
    public static final int PALETLI_BUZ = 2;

    // Sıçrayan robot
    public static final int SICRAYAN_DUZ = 1;
    public static final int SICRAYAN_TOZ = 2;
    public static final int SICRAYAN_KAYA = 2;
    public static final int SICRAYAN_BUZ = 2;

    // Havalı robot
    public static final int HAVALI_DUZ = 1;
    public static final int HAVALI_TOZ = 1;
    public static final int HAVALI_KAYA = 1;
    public static final int HAVALI_BUZ = 1;
    public static final int HAVALI_GOL = 1;

    // Kızaklı robot
    public static final int KIZAKLI_DUZ = 1;
    public static final int KIZAKLI_TOZ = 2;
    public static final int KIZAKLI_KAYA = 3;
    public static final int KIZAKLI_BUZ = 1;

   

 // Kara delik maliyetleri
    public static final int KARA_DELIK_NORMAL_MALIYETI = 1;
    public static final int KARA_DELIK_KALKANLI_MALIYETI = 3;

    // Yerçekimi kalkanlı gövdenin diğer zeminleri
    public static final int YERCEKIMI_DUZ = 1;
    public static final int YERCEKIMI_TOZ = 2;
    public static final int YERCEKIMI_KAYA = 3;
    public static final int YERCEKIMI_BUZ = 2;

    // Komut sınırları
    public static final int MIN_ADIM = 1;
    public static final int MAX_ADIM = 99;

}
