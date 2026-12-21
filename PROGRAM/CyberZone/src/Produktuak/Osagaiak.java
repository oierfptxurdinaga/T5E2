package Produktuak;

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
