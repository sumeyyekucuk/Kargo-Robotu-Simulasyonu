package RobotGovdesi;
import sabitler.Sabitler;
import yetenek.BuzDavranisi;
public class KizakliGovde extends Govde {
	
	public KizakliGovde() {
		super("KIZAKLI",Sabitler.KIZAKLI_DUZ,Sabitler.KIZAKLI_TOZ,
				Sabitler.KIZAKLI_KAYA,Sabitler.KIZAKLI_BUZ);
	}
	

    @Override
    public BuzDavranisi getBuzDavranisi() {
        return BuzDavranisi.KAYAN;
    }
}
