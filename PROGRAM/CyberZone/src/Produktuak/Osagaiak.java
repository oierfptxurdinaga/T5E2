package Produktuak;

import java.util.ArrayList;

public class Osagaiak extends Produktuak {
	private String mota;
	private String modeloa;
	private double prezioa;
	

	public Osagaiak(int inid_inbentario, String inizena, int inkant,String inmota,String inmodeloa,double inprezioa) {
		super(inid_inbentario, inizena, inkant);
		this.mota=inmota;
		this.modeloa=inmodeloa;
		this.prezioa=inprezioa;
	}


	public static ArrayList<Osagaiak> osagaikaSortu() {
		ArrayList<Osagaiak> osagaika = new ArrayList<>();

		osagaika.add(new Osagaiak(9,"Funko POP",10,"POP", "FUNKO-01",30.00
		));

		osagaika.add(new Osagaiak(10,"VR Betaurrekoak",10,"VR","PSVR2",400.00
		));

		osagaika.add(new Osagaiak(11,"BOLANTEA",10,"3600","G29",260.00
		));

		osagaika.add(new Osagaiak(12,"ENTZUNGAILUAK",10,"PRO GAMER","LAP-X1",60.00
		));

		return osagaika;
	}

	public String getMota() {
		return mota;
	}


	public void setMota(String mota) {
		this.mota = mota;
	}


	public String getModeloa() {
		return modeloa;
	}


	public void setModeloa(String modeloa) {
		this.modeloa = modeloa;
	}


	public double getPrezioa() {
		return prezioa;
	}


	public void setPrezioa(double prezioa) {
		this.prezioa = prezioa;
	}


	@Override
	public String toString() {
		return "Osagaiak [mota=" + mota + ", modeloa=" + modeloa + ", prezioa=" + prezioa + "]";
	}
	

}
