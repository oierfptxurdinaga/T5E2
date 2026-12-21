package NormalUser;

public class PuntuakTrukatu extends ZurePerfila {

	public PuntuakTrukatu(int puntuak, String egoera) {
		super(puntuak, egoera);
	}

	@Override
	public int puntuakTrukatu(int Puntuak, String egoera) {

		String akt = "E-aktiboa";

		if (egoera.equalsIgnoreCase(akt)) {

			setPuntuak(0);
			return 0;

		} else if (Puntuak > 0 && Puntuak <= getPuntuak()) {

			setPuntuak(getPuntuak() - Puntuak);

		}

		return getPuntuak();

	}

}