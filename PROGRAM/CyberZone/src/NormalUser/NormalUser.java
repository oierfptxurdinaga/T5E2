package NormalUser;

import java.time.LocalDate;

public class NormalUser {

	public abstract static class ZurePerfila {
		private int id_pertsona;
		private int puntuak;
		private String egoera;
		private LocalDate erregistro_data;

		public ZurePerfila(int id_pertsona, int puntuak, String egoera, LocalDate erregistro_data) {
			this.id_pertsona = id_pertsona;
			this.puntuak = puntuak;
			this.egoera = egoera;
			this.erregistro_data = erregistro_data;
		}

		public ZurePerfila(int puntuak, String egoera) {
			this.puntuak = puntuak;
			this.egoera = egoera;
		}

		public int getId_pertsona() { return id_pertsona; }
		public void setId_pertsona(int id_pertsona) { this.id_pertsona = id_pertsona; }

		public int getPuntuak() { return puntuak; }
		public void setPuntuak(int puntuak) { this.puntuak = puntuak; }

		public String getEgoera() { return egoera; }
		public void setEgoera(String egoera) { this.egoera = egoera; }

		public LocalDate getErregistro_data() { return erregistro_data; }
		public void setErregistro_data(LocalDate erregistro_data) { this.erregistro_data = erregistro_data; }

		public abstract int puntuakTrukatu(int Puntuak, String egoera);
	}

	public static class PuntuakTrukatu extends ZurePerfila {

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
}