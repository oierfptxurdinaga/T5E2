package Produktuak;

import java.util.ArrayList;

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
	
	public static ArrayList<Kontsolak> kontsolakSortu() {
		ArrayList<Kontsolak> kontsolak = new ArrayList<>();

		kontsolak.add(new Kontsolak(5,"PS5",10,"Sony","SN-PS5-001","Berria", 1200.00
		));

		kontsolak.add(new Kontsolak(6,"Nintendo Switch 2",10,"Nintendo","SN-NSW2-001","Berria", 1625.00
		));

		kontsolak.add(new Kontsolak(7,"Xbox Series X",10,"Microsoft","SN-XBSX-001","Berria", 490.00
		));

		kontsolak.add(new Kontsolak(8,"Sega Dreamcast",10,"Sega","SN-SDC-001","Erabilia", 100.00
		));

		return kontsolak;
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
		

