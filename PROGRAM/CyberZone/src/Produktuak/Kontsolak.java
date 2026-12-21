package Produktuak;

public class Kontsolak extends Produktuak {
	private String fabrikatzailea;
	private String serie_zk;
	private String egoera;
	private double prezioa;
	
	public Kontsolak(int inid_inbentario, String inizena, int inkant,String infabrikatzailea,String inserie_zk,String inegoera,double inprezioa) {
		super(inid_inbentario, inizena, inkant);
		this.fabrikatzailea=infabrikatzailea;
		this.serie_zk=inserie_zk;
		this.egoera=inegoera;
		this.prezioa=inprezioa;
		
	}

	public String getFabrikatzailea() {
		return fabrikatzailea;
	}

	public void setFabrikatzailea(String fabrikatzailea) {
		this.fabrikatzailea = fabrikatzailea;
	}

	public String getSerie_zk() {
		return serie_zk;
	}

	public void setSerie_zk(String serie_zk) {
		this.serie_zk = serie_zk;
	}

	public String getEgoera() {
		return egoera;
	}

	public void setEgoera(String egoera) {
		this.egoera = egoera;
	}

	public double getPrezioa() {
		return prezioa;
	}

	public void setPrezioa(double prezioa) {
		this.prezioa = prezioa;
	}

	@Override
	public String toString() {
		return "Kontsolak [fabrikatzailea=" + fabrikatzailea + ", serie_zk=" + serie_zk + ", egoera=" + egoera
				+ ", prezioa=" + prezioa + "]";
	}


	
	

}
		

