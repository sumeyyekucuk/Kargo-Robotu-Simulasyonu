package RobotGovdesi;
import sabitler.Sabitler;
import yetenek.KayaDavranisi;

public class SicrayanGovde extends Govde{
	
	public SicrayanGovde() {
		super("SICRAYAN",Sabitler.SICRAYAN_DUZ,Sabitler.SICRAYAN_TOZ,
				Sabitler.SICRAYAN_KAYA,Sabitler.SICRAYAN_BUZ);
	}
	

    @Override
    public KayaDavranisi getKayaDavranisi() {
        return KayaDavranisi.ATLAYAN;
    }

}
