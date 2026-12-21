package Produktuak;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class Jokuak extends Produktuak {
	private String generoa;
	private int pegi;
	private Date argitaletze_data;
	private String garatzailea;

	public Jokuak(int inid_inbentario, String inizena, int inkant, String generoa, int pegi, Date argitaletze_data,
			String garatzailea, double prezioa) {
		super(inid_inbentario, inizena, inkant, prezioa);
		this.generoa = generoa;
		this.pegi = pegi;
		this.argitaletze_data = argitaletze_data;
		this.garatzailea = garatzailea;
	}

	@Override
	public String getMotaProduktua() {
		return "Jokua";
	}

	public static ArrayList<Jokuak> jokuakSortu() {
		ArrayList<Jokuak> jokuak = new ArrayList<>();

		jokuak.add(new Jokuak(1, "FC 27", 10, "Kirolak", 3,
				new GregorianCalendar(2026, Calendar.JANUARY, 1).getTime(), "EA Sports", 69.99));

		jokuak.add(new Jokuak(2, "Zelda:Ocarina of Time", 10, "Akzio-abentura", 12,
				new GregorianCalendar(1998, Calendar.NOVEMBER, 21).getTime(), "Nintendo", 49.99));

		jokuak.add(new Jokuak(3, "GTA 6", 10, "Akzioa", 18,
				new GregorianCalendar(2026, Calendar.JANUARY, 1).getTime(), "Rockstar Games", 79.99));

		jokuak.add(new Jokuak(4, "NBA 2K 27", 10, "Kirolak", 3,
				new GregorianCalendar(2026, Calendar.JANUARY, 1).getTime(), "Visual Concepts", 69.99));

		return jokuak;
	}

	public String getGeneroa() {
		return generoa;
	}

	public void setGeneroa(String generoa) {
		this.generoa = generoa;
	}

	public int getPegi() {
		return pegi;
	}

	public void setPegi(int pegi) {
		this.pegi = pegi;
	}

	public Date getArgitaletze_data() {
		return argitaletze_data;
	}

	public void setArgitaletze_data(Date argitaletze_data) {
		this.argitaletze_data = argitaletze_data;
	}

	public String getGaratzailea() {
		return garatzailea;
	}

	public void setGaratzailea(String garatzailea) {
		this.garatzailea = garatzailea;
	}

	@Override
	public String toString() {
		return "Jokuak [" + super.toString() + ", generoa=" + generoa + ", pegi=" + pegi
				+ ", argitaletze_data=" + argitaletze_data + ", garatzailea=" + garatzailea + "]";
	}
}