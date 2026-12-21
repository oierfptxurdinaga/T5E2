package Produktuak;

import java.time.LocalDate;

public class Jokuak extends Produktuak{
	private String generoa;
	private int pegi;
	private LocalDate argitaletze_data;
	private String garatzailea;
	private Double prezioa;

	
	
	/**
	 * @param inid_inbentario
	 * @param inizena
	 * @param inkant
	 * @param generoa
	 * @param pegi
	 * @param argitaletze_data
	 * @param garatzailea
	 * @param prezioa
	 */
	public Jokuak(int inid_inbentario, String inizena, int inkant, String generoa, int pegi, LocalDate argitaletze_data,
			String garatzailea, Double prezioa) {
		super(inid_inbentario, inizena, inkant);
		this.generoa = generoa;
		this.pegi = pegi;
		this.argitaletze_data = argitaletze_data;
		this.garatzailea = garatzailea;
		this.prezioa = prezioa;
	}
	/**
	 * @return the generoa
	 */
	public String getGeneroa() {
		return generoa;
	}
	/**
	 * @param generoa the generoa to set
	 */
	public void setGeneroa(String generoa) {
		this.generoa = generoa;
	}
	/**
	 * @return the pegi
	 */
	public int getPegi() {
		return pegi;
	}
	/**
	 * @param pegi the pegi to set
	 */
	public void setPegi(int pegi) {
		this.pegi = pegi;
	}
	/**
	 * @return the argitaletze_data
	 */
	public LocalDate getArgitaletze_data() {
		return argitaletze_data;
	}
	/**
	 * @param argitaletze_data the argitaletze_data to set
	 */
	public void setArgitaletze_data(LocalDate argitaletze_data) {
		this.argitaletze_data = argitaletze_data;
	}
	/**
	 * @return the garatzailea
	 */
	public String getGaratzailea() {
		return garatzailea;
	}
	/**
	 * @param garatzailea the garatzailea to set
	 */
	public void setGaratzailea(String garatzailea) {
		this.garatzailea = garatzailea;
	}
	/**
	 * @return the prezioa
	 */
	public Double getPrezioa() {
		return prezioa;
	}
	/**
	 * @param prezioa the prezioa to set
	 */
	public void setPrezioa(Double prezioa) {
		this.prezioa = prezioa;
	}
	@Override
	public String toString() {
		return "Jokuak [generoa=" + generoa + ", pegi=" + pegi + ", argitaletze_data=" + argitaletze_data
				+ ", garatzailea=" + garatzailea + ", prezioa=" + prezioa + "]";
	}
	
	
	
	
	
	

}
