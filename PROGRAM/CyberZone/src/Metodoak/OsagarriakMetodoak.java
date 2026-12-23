package Metodoak;

import java.util.ArrayList;
import java.util.Scanner;

import Produktuak.Osagaiak;

public class OsagarriakMetodoak {

	private static final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
	private static final String RESET          = "\u001B[0m";
	private static final String CYAN           = "\u001B[36m";
	private static final String MAGENTA        = "\u001B[35m";
	private static final String VERDE          = "\u001B[32m";
	private static final String AMARILLO       = "\u001B[33m";
	private static final String ROJO           = "\u001B[31m";
	private static final String NEGRITA        = "\u001B[1m";

	private static ArrayList<Osagaiak> osagaiak = Osagaiak.osagaikaSortu();

	public static ArrayList<Osagaiak> getOsagaiak() {
		return osagaiak;
	}

	public static void osagarriaGehitu(Scanner sc) {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: OSAGARRIA GEHITU");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		try {
			int id = 1;
			for (Osagaiak o : osagaiak) {
				if (o.getId_inbentario() >= id) {
					id = o.getId_inbentario() + 1;
				}
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Izena: " + RESET);
			String izena = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Stock kantitatea: " + RESET);
			int kant = Integer.parseInt(sc.nextLine().trim());

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Mota: " + RESET);
			String mota = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Modeloa: " + RESET);
			String modeloa = sc.nextLine().trim();

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Prezioa (€): " + RESET);
			double prezioa = Double.parseDouble(sc.nextLine().trim().replace(",", "."));

			if (izena.isEmpty() || mota.isEmpty() || modeloa.isEmpty()) {
				System.out.println(ROJO + NEGRITA + "\n [!] Eremu guztiak bete behar dira." + RESET);
				return;
			}

			osagaiak.add(new Osagaiak(id, izena, kant, mota, modeloa, prezioa));
			System.out.println(VERDE + NEGRITA + "\n [OK] Osagarria gehitu da (ID: " + id + ")." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Zenbaki formatu okerra sartu duzu." + RESET);
		}
	}

	public static void osagarriakIkusi() {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: OSAGARRIAK");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		if (osagaiak.isEmpty()) {
			System.out.println(AMARILLO + " [!] Ez dago osagarririk erregistratuta." + RESET);
			return;
		}

		for (Osagaiak o : osagaiak) {
			System.out.println(MAGENTA + " » " + VERDE + "[ID: " + o.getId_inbentario() + "] " + RESET + NEGRITA + o.getIzena() + RESET);
			System.out.println("   Stock: " + o.getKant() + " | Mota: " + o.getMota() + " | Modeloa: " + o.getModeloa());
			System.out.println("   Prezioa: " + VERDE + o.getPrezioa() + "€" + RESET);
			System.out.println(CYAN + bordeSimple + RESET);
		}
	}

	public static void osagarriaAldatu(Scanner sc) {
		osagarriakIkusi();
		if (osagaiak.isEmpty()) {
			return;
		}

		try {
			System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Aldatu nahi duzun IDa (0 atzera): " + RESET);
			int id = Integer.parseInt(sc.nextLine().trim());
			if (id == 0) {
				return;
			}

			Osagaiak aurkitua = null;
			for (Osagaiak o : osagaiak) {
				if (o.getId_inbentario() == id) {
					aurkitua = o;
					break;
				}
			}

			if (aurkitua == null) {
				System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu ID hori duen osagarririk." + RESET);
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

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Mota [" + aurkitua.getMota() + "]: " + RESET);
			String mota = sc.nextLine().trim();
			if (!mota.isEmpty()) {
				aurkitua.setMota(mota);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Modeloa [" + aurkitua.getModeloa() + "]: " + RESET);
			String modeloa = sc.nextLine().trim();
			if (!modeloa.isEmpty()) {
				aurkitua.setModeloa(modeloa);
			}

			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Prezioa [" + aurkitua.getPrezioa() + "]: " + RESET);
			String prezioaStr = sc.nextLine().trim().replace(",", ".");
			if (!prezioaStr.isEmpty()) {
				aurkitua.setPrezioa(Double.parseDouble(prezioaStr));
			}

			System.out.println(VERDE + NEGRITA + "\n [OK] Osagarria eguneratu da." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Zenbaki formatu okerra sartu duzu." + RESET);
		}
	}

	public static void osagarriaEzabatu(Scanner sc) {
		osagarriakIkusi();
		if (osagaiak.isEmpty()) {
			return;
		}

		try {
			System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Ezabatu nahi duzun IDa (0 atzera): " + RESET);
			int id = Integer.parseInt(sc.nextLine().trim());
			if (id == 0) {
				return;
			}

			for (int i = 0; i < osagaiak.size(); i++) {
				if (osagaiak.get(i).getId_inbentario() == id) {
					System.out.print(AMARILLO + " [?] Ziur zaude '" + osagaiak.get(i).getIzena() + "' ezabatu nahi duzula? (B/E): " + RESET);
					String erantzuna = sc.nextLine().trim();

					if (erantzuna.equalsIgnoreCase("B")) {
						osagaiak.remove(i);
						System.out.println(VERDE + NEGRITA + " [OK] Osagarria ezabatu da." + RESET);
					} else {
						System.out.println(AMARILLO + " [i] Ekintza bertan behera utzi da." + RESET);
					}
					return;
				}
			}

			System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu ID hori duen osagarririk." + RESET);

		} catch (NumberFormatException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Sartu zenbaki oso bat." + RESET);
		}
	}
}