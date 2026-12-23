package Metodoak;

import java.util.ArrayList;
import java.util.Scanner;

import Produktuak.Kontsolak;

public class KontzolakMetodoak {

	private static final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
	private static final String RESET          = "\u001B[0m";
	private static final String CYAN           = "\u001B[36m";
	private static final String MAGENTA        = "\u001B[35m";
	private static final String VERDE          = "\u001B[32m";
	private static final String AMARILLO       = "\u001B[33m";
	private static final String ROJO           = "\u001B[31m";
	private static final String NEGRITA        = "\u001B[1m";

	private static ArrayList<Kontsolak> kontsolak = Kontsolak.kontsolakSortu();

	public static ArrayList<Kontsolak> getKontsolak() {
		return kontsolak;
	}

	public static void kontzolaGehitu(Scanner sc) {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: KONTZOLA GEHITU");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		try {
			int id = 1;
			for (Kontsolak k : kontsolak) {
				if (k.getId_inbentario() >= id) {
					id = k.getId_inbentario() + 1;
				}
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Izena: " + RESET);
			String izena = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Stock kantitatea: " + RESET);
			int kant = Integer.parseInt(sc.nextLine().trim());

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Fabrikatzailea: " + RESET);
			String fabrikatzailea = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Serie zenbakia: " + RESET);
			String serieZk = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Egoera (Berria / Erabilia): " + RESET);
			String egoera = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Prezioa (€): " + RESET);
			double prezioa = Double.parseDouble(sc.nextLine().trim().replace(",", "."));

			if (izena.isEmpty() || fabrikatzailea.isEmpty() || serieZk.isEmpty() || egoera.isEmpty()) {
				System.out.println(ROJO + NEGRITA + "\n [!] Eremu guztiak bete behar dira." + RESET);
				return;
			}

			kontsolak.add(new Kontsolak(id, izena, kant, fabrikatzailea, serieZk, egoera, prezioa));
			System.out.println(VERDE + NEGRITA + "\n [OK] Kontzola gehitu da (ID: " + id + ")." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Zenbaki formatu okerra sartu duzu." + RESET);
		}
	}

	public static void kontzolakIkusi() {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: KONTZOLAK");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		if (kontsolak.isEmpty()) {
			System.out.println(AMARILLO + " [!] Ez dago kontzolarik erregistratuta." + RESET);
			return;
		}

		for (Kontsolak k : kontsolak) {
			System.out.println(MAGENTA + " » " + VERDE + "[ID: " + k.getId_inbentario() + "] " + RESET + NEGRITA + k.getIzena() + RESET);
			System.out.println("   Stock: " + k.getKant() + " | Fabrikatzailea: " + k.getFabrikatzailea() + " | Egoera: " + k.getEgoera());
			System.out.println("   Serie Zk.: " + k.getSerie_zk() + " | Prezioa: " + VERDE + k.getPrezioa() + "€" + RESET);
			System.out.println(CYAN + bordeSimple + RESET);
		}
	}

	public static void kontzolaAldatu(Scanner sc) {
		kontzolakIkusi();
		if (kontsolak.isEmpty()) {
			return;
		}

		try {
			System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Aldatu nahi duzun IDa (0 atzera): " + RESET);
			int id = Integer.parseInt(sc.nextLine().trim());
			if (id == 0) {
				return;
			}

			Kontsolak aurkitua = null;
			for (Kontsolak k : kontsolak) {
				if (k.getId_inbentario() == id) {
					aurkitua = k;
					break;
				}
			}

			if (aurkitua == null) {
				System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu ID hori duen kontzolarik." + RESET);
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

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Fabrikatzailea [" + aurkitua.getFabrikatzailea() + "]: " + RESET);
			String fabrikatzailea = sc.nextLine().trim();
			if (!fabrikatzailea.isEmpty()) {
				aurkitua.setFabrikatzailea(fabrikatzailea);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Serie Zk. [" + aurkitua.getSerie_zk() + "]: " + RESET);
			String serieZk = sc.nextLine().trim();
			if (!serieZk.isEmpty()) {
				aurkitua.setSerie_zk(serieZk);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Egoera [" + aurkitua.getEgoera() + "]: " + RESET);
			String egoera = sc.nextLine().trim();
			if (!egoera.isEmpty()) {
				aurkitua.setEgoera(egoera);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Prezioa [" + aurkitua.getPrezioa() + "]: " + RESET);
			String prezioaStr = sc.nextLine().trim().replace(",", ".");
			if (!prezioaStr.isEmpty()) {
				aurkitua.setPrezioa(Double.parseDouble(prezioaStr));
			}

			System.out.println(VERDE + NEGRITA + "\n [OK] Kontzola eguneratu da." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Zenbaki formatu okerra sartu duzu." + RESET);
		}
	}

	public static void kontzolaEzabatu(Scanner sc) {
		kontzolakIkusi();
		if (kontsolak.isEmpty()) {
			return;
		}

		try {
			System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Ezabatu nahi duzun IDa (0 atzera): " + RESET);
			int id = Integer.parseInt(sc.nextLine().trim());
			if (id == 0) {
				return;
			}

			for (int i = 0; i < kontsolak.size(); i++) {
				if (kontsolak.get(i).getId_inbentario() == id) {
					System.out.print(AMARILLO + " [?] Ziur zaude '" + kontsolak.get(i).getIzena() + "' ezabatu nahi duzula? (B/E): " + RESET);
					String erantzuna = sc.nextLine().trim();

					if (erantzuna.equalsIgnoreCase("B")) {
						kontsolak.remove(i);
						System.out.println(VERDE + NEGRITA + " [OK] Kontzola ezabatu da." + RESET);
					} else {
						System.out.println(AMARILLO + " [i] Ekintza bertan behera utzi da." + RESET);
					}
					return;
				}
			}

			System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu ID hori duen kontzolarik." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Sartu zenbaki oso bat." + RESET);
		}
	}
}