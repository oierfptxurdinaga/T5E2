package Metodoak;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Scanner;

import Produktuak.Jokuak;

public class VideojokoakMetodoak {

	private static final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
	private static final String RESET          = "\u001B[0m";
	private static final String CYAN           = "\u001B[36m";
	private static final String MAGENTA        = "\u001B[35m";
	private static final String VERDE          = "\u001B[32m";
	private static final String AMARILLO       = "\u001B[33m";
	private static final String ROJO           = "\u001B[31m";
	private static final String NEGRITA        = "\u001B[1m";

	private static ArrayList<Jokuak> jokuak = Jokuak.jokuakSortu();

	public static ArrayList<Jokuak> getJokuak() {
		return jokuak;
	}

	public static void videojokoaGehitu(Scanner sc) {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: VIDEOJOKOA GEHITU");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		try {
			int id = 1;
			for (Jokuak j : jokuak) {
				if (j.getId_inbentario() >= id) {
					id = j.getId_inbentario() + 1;
				}
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Izena: " + RESET);
			String izena = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Stock kantitatea: " + RESET);
			int kant = Integer.parseInt(sc.nextLine().trim());

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Generoa: " + RESET);
			String generoa = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "PEGI (3, 7, 12, 16, 18): " + RESET);
			int pegi = Integer.parseInt(sc.nextLine().trim());

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Argitaletze urtea (adib. 2026): " + RESET);
			int urtea = Integer.parseInt(sc.nextLine().trim());

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Argitaletze hilabetea (1-12): " + RESET);
			int hilabetea = Integer.parseInt(sc.nextLine().trim());

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Argitaletze eguna (1-31): " + RESET);
			int eguna = Integer.parseInt(sc.nextLine().trim());

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Garatzailea: " + RESET);
			String garatzailea = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Prezioa (€): " + RESET);
			double prezioa = Double.parseDouble(sc.nextLine().trim().replace(",", "."));

			if (izena.isEmpty() || generoa.isEmpty() || garatzailea.isEmpty()) {
				System.out.println(ROJO + NEGRITA + "\n [!] Eremu guztiak bete behar dira." + RESET);
				return;
			}

			Date data = new GregorianCalendar(urtea, hilabetea - 1, eguna).getTime();
			jokuak.add(new Jokuak(id, izena, kant, generoa, pegi, data, garatzailea, prezioa));
			System.out.println(VERDE + NEGRITA + "\n [OK] Videojokoa gehitu da (ID: " + id + ")." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Zenbaki formatu okerra sartu duzu." + RESET);
		}
	}

	public static void videojokoakIkusi() {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: VIDEOJOKOAK");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		if (jokuak.isEmpty()) {
			System.out.println(AMARILLO + " [!] Ez dago videojokorik erregistratuta." + RESET);
			return;
		}

		Calendar cal = Calendar.getInstance();
		for (Jokuak j : jokuak) {
			cal.setTime(j.getArgitaletze_data());
			String dataTestua = cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH);

			System.out.println(MAGENTA + " » " + VERDE + "[ID: " + j.getId_inbentario() + "] " + RESET + NEGRITA + j.getIzena() + RESET);
			System.out.println("   Stock: " + j.getKant() + " | Generoa: " + j.getGeneroa() + " | PEGI: " + j.getPegi());
			System.out.println("   Data: " + dataTestua + " | Garatzailea: " + j.getGaratzailea() + " | Prezioa: " + VERDE + j.getPrezioa() + "€" + RESET);
			System.out.println(CYAN + bordeSimple + RESET);
		}
	}

	public static void videojokoaAldatu(Scanner sc) {
		videojokoakIkusi();
		if (jokuak.isEmpty()) {
			return;
		}

		try {
			System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Aldatu nahi duzun IDa (0 atzera): " + RESET);
			int id = Integer.parseInt(sc.nextLine().trim());
			if (id == 0) {
				return;
			}

			Jokuak aurkitua = null;
			for (Jokuak j : jokuak) {
				if (j.getId_inbentario() == id) {
					aurkitua = j;
					break;
				}
			}

			if (aurkitua == null) {
				System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu ID hori duen videojokorik." + RESET);
				return;
			}

			System.out.println(AMARILLO + "\n [i] Sakatu ENTER uneko balioa mantentzeko.\n" + RESET);

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Izena [" + aurkitua.getIzena() + "]: " + RESET);
			String izena = sc.nextLine().trim();
			if (!izena.isEmpty()) {
				aurkitua.setIzena(izena);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Stock [" + aurkitua.getKant() + "]: " + RESET);
			String kantStr = sc.nextLine().trim();
			if (!kantStr.isEmpty()) {
				aurkitua.setKant(Integer.parseInt(kantStr));
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Generoa [" + aurkitua.getGeneroa() + "]: " + RESET);
			String generoa = sc.nextLine().trim();
			if (!generoa.isEmpty()) {
				aurkitua.setGeneroa(generoa);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "PEGI [" + aurkitua.getPegi() + "]: " + RESET);
			String pegiStr = sc.nextLine().trim();
			if (!pegiStr.isEmpty()) {
				aurkitua.setPegi(Integer.parseInt(pegiStr));
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Garatzailea [" + aurkitua.getGaratzailea() + "]: " + RESET);
			String garatzailea = sc.nextLine().trim();
			if (!garatzailea.isEmpty()) {
				aurkitua.setGaratzailea(garatzailea);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Prezioa [" + aurkitua.getPrezioa() + "]: " + RESET);
			String prezioaStr = sc.nextLine().trim().replace(",", ".");
			if (!prezioaStr.isEmpty()) {
				aurkitua.setPrezioa(Double.parseDouble(prezioaStr));
			}

			System.out.println(VERDE + NEGRITA + "\n [OK] Videojokoa eguneratu da." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Zenbaki formatu okerra sartu duzu." + RESET);
		}
	}

	public static void videojokoaEzabatu(Scanner sc) {
		videojokoakIkusi();
		if (jokuak.isEmpty()) {
			return;
		}

		try {
			System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Ezabatu nahi duzun IDa (0 atzera): " + RESET);
			int id = Integer.parseInt(sc.nextLine().trim());
			if (id == 0) {
				return;
			}

			for (int i = 0; i < jokuak.size(); i++) {
				if (jokuak.get(i).getId_inbentario() == id) {
					System.out.print(AMARILLO + " [?] Ziur zaude '" + jokuak.get(i).getIzena() + "' ezabatu nahi duzula? (B/E): " + RESET);
					String erantzuna = sc.nextLine().trim();

					if (erantzuna.equalsIgnoreCase("B")) {
						jokuak.remove(i);
						System.out.println(VERDE + NEGRITA + " [OK] Videojokoa ezabatu da." + RESET);
					} else {
						System.out.println(AMARILLO + " [i] Ekintza bertan behera utzi da." + RESET);
					}
					return;
				}
			}

			System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu ID hori duen videojokorik." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Sartu zenbaki oso bat." + RESET);
		}
	}
}