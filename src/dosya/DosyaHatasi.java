package dosya;

public class DosyaHatasi extends Exception {
	
	public DosyaHatasi(  String dosya,  int satirNo,
            String neden) {

        super(
            dosya + " - satir " + satirNo
            + ": " + neden
        );
}
}