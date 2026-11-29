package RobotGovdesi;
import yetenek.KaraDelikDavranisi;
import sabitler.Sabitler;

public class YercekimiKalkanliGovde extends Govde{
	
	public  YercekimiKalkanliGovde() {
		super("YERCEKIMI_KALKANLI",Sabitler.YERCEKIMI_DUZ,
				Sabitler.YERCEKIMI_TOZ,Sabitler.YERCEKIMI_KAYA,Sabitler.YERCEKIMI_BUZ);
		
	}
	@Override
	public KaraDelikDavranisi getKaraDelikDavranisi() {
		return KaraDelikDavranisi.KORUMALI;
	}

}
