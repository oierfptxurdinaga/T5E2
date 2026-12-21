package Produktuak;

public abstract class Produktuak {
	private int id_inbentario;
	private String izena;
	private int kant;
	private double prezioa;

	public Produktuak(int inid_inbentario, String inizena, int inkant, double inprezioa) {
		this.id_inbentario = inid_inbentario;
		this.izena = inizena;
		this.kant = inkant;
		this.prezioa = inprezioa;
	}


	public abstract String getMotaProduktua();

	public boolean saldu(int kantsalduta) {
		if (kantsalduta > 0 && kantsalduta <= this.kant) {
			this.kant -= kantsalduta;
			return true;
		}
		return false;
	}

	public int getId_inbentario() {
		return id_inbentario;
	}

	public void setId_inbentario(int id_inbentario) {
		this.id_inbentario = id_inbentario;
	}

	public String getIzena() {
		return izena;
	}

	public void setIzena(String izena) {
		this.izena = izena;
	}

	public int getKant() {
		return kant;
	}

	public void setKant(int kant) {
		this.kant = kant;
	}

	public double getPrezioa() {
		return prezioa;
	}

	public void setPrezioa(double prezioa) {
		this.prezioa = prezioa;
	}

	@Override
	public String toString() {
		return "id_inbentario=" + id_inbentario + ", izena=" + izena + ", kant=" + kant + ", prezioa=" + prezioa;
	}
}