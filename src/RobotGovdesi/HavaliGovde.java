package RobotGovdesi;
import sabitler.Sabitler;
import yetenek.TozDavranisi;

public class HavaliGovde extends Govde {

	public HavaliGovde() {
		super("HAVALI", 
				Sabitler.HAVALI_DUZ,
				Sabitler.HAVALI_TOZ,
				Sabitler.HAVALI_KAYA,
				Sabitler.HAVALI_BUZ);
	}
	
	@Override
    public TozDavranisi getTozDavranisi() {
        return TozDavranisi.SAVRULAN;
    }

    @Override
    public boolean goleGirebilir() {
        return true;
    }
	

}
