package Metodoak;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class ErabiltzaileakMetodoak {

	private static final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
	private static final String RESET          = "\u001B[0m";
	private static final String CYAN           = "\u001B[36m";
	private static final String MAGENTA        = "\u001B[35m";
	private static final String VERDE          = "\u001B[32m";
	private static final String AMARILLO       = "\u001B[33m";
	private static final String ROJO           = "\u001B[31m";
	private static final String NEGRITA        = "\u001B[1m";

	private static final String ARCHIVO_DATOS = "datos.dat";
	private static final String ADMIN_USER    = "a";

	public static void erabiltzaileaSortu(Scanner sc) {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: ERABILTZAILEA SORTU");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Izen Abizenak: " + RESET);
		String izena = sc.nextLine().trim();

		System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Erabiltzaile Izena: " + RESET);
		String erabiltzailea = sc.nextLine().trim();

		System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Pasahitza: " + RESET);
		String pasahitza = sc.nextLine().trim();

		if (izena.isEmpty() || erabiltzailea.isEmpty() || pasahitza.isEmpty()) {
			System.out.println(ROJO + NEGRITA + "\n [!] Eremu guztiak bete behar dira." + RESET);
			return;
		}

		if (izena.contains(";") || erabiltzailea.contains(";") || pasahitza.contains(";")) {
			System.out.println(ROJO + NEGRITA + "\n [!] Ez da onartzen ';' karakterea erabiltzea." + RESET);
			return;
		}

		ArrayList<String> lerroak = irakurriFitxategia();
		if (erabiltzailea.equalsIgnoreCase(ADMIN_USER)) {
			System.out.println(ROJO + NEGRITA + "\n [!] Erabiltzaile-izen hori ezin da erabili." + RESET);
			return;
		}

		for (String lerroa : lerroak) {
			String[] datuak = lerroa.split(";");
			if (datuak.length >= 3 && datuak[0].equalsIgnoreCase(erabiltzailea)) {
				System.out.println(ROJO + NEGRITA + "\n [!] Erabiltzaile-izen hori dagoeneko existitzen da." + RESET);
				return;
			}
		}

		try (FileWriter fw = new FileWriter(ARCHIVO_DATOS, true);
			 BufferedWriter bw = new BufferedWriter(fw);
			 PrintWriter pw = new PrintWriter(bw)) {

			pw.println(erabiltzailea + ";" + pasahitza + ";" + izena);
			System.out.println(VERDE + NEGRITA + "\n [OK] Erabiltzailea sortu da." + RESET);

		} catch (IOException e) {
			System.out.println(ROJO + NEGRITA + "\n [!] Errorea fitxategian idaztean: " + e.getMessage() + RESET);
		}
	}

	public static void erabiltzaileakIkusi() {
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		System.out.println();
		System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: ERABILTZAILEAK");
		System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);

		ArrayList<String> lerroak = irakurriFitxategia();
		if (lerroak.isEmpty()) {
			System.out.println(AMARILLO + " [!] Ez dago erabiltzailerik erregistratuta." + RESET);
			return;
		}

		int kont = 1;
		for (String lerroa : lerroak) {
			String[] datuak = lerroa.split(";");
			if (datuak.length >= 3) {
				System.out.println(MAGENTA + " » " + VERDE + "[" + kont + "] " + RESET + NEGRITA + datuak[0] + RESET);
				System.out.println("   Izena: " + datuak[2] + " | Pasahitza: " + datuak[1]);
				System.out.println(CYAN + bordeSimple + RESET);
				kont++;
			}
		}
	}

	public static void erabiltzaileaAldatu(Scanner sc) {
		erabiltzaileakIkusi();
		ArrayList<String> lerroak = irakurriFitxategia();
		if (lerroak.isEmpty()) {
			return;
		}

		System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Aldatu nahi duzun erabiltzaile-izena (0 atzera): " + RESET);
		String bilatua = sc.nextLine().trim();
		if (bilatua.equals("0") || bilatua.isEmpty()) {
			return;
		}

		boolean aurkitua = false;
		for (int i = 0; i < lerroak.size(); i++) {
			String[] datuak = lerroak.get(i).split(";");
			if (datuak.length >= 3 && datuak[0].equalsIgnoreCase(bilatua)) {
				aurkitua = true;

				System.out.println(AMARILLO + "\n [i] Sakatu ENTER uneko balioa mantentzeko.\n" + RESET);

				System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Izen Abizenak [" + datuak[2] + "]: " + RESET);
				String izenBerria = sc.nextLine().trim();
				if (izenBerria.isEmpty()) {
					izenBerria = datuak[2];
				}

				System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Pasahitza [" + datuak[1] + "]: " + RESET);
				String passBerria = sc.nextLine().trim();
				if (passBerria.isEmpty()) {
					passBerria = datuak[1];
				}

				if (izenBerria.contains(";") || passBerria.contains(";")) {
					System.out.println(ROJO + NEGRITA + "\n [!] Ez da onartzen ';' karakterea erabiltzea." + RESET);
					return;
				}

				lerroak.set(i, datuak[0] + ";" + passBerria + ";" + izenBerria);
				gordeFitxategia(lerroak);
				System.out.println(VERDE + NEGRITA + "\n [OK] Erabiltzailea eguneratu da." + RESET);
				break;
			}
		}

		if (!aurkitua) {
			System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu '" + bilatua + "' erabiltzailea." + RESET);
		}
	}

	public static void erabiltzaileaEzabatu(Scanner sc) {
		erabiltzaileakIkusi();
		ArrayList<String> lerroak = irakurriFitxategia();
		if (lerroak.isEmpty()) {
			return;
		}

		System.out.print(MAGENTA + "\n » " + RESET + NEGRITA + "Ezabatu nahi duzun erabiltzaile-izena (0 atzera): " + RESET);
		String bilatua = sc.nextLine().trim();
		if (bilatua.equals("0") || bilatua.isEmpty()) {
			return;
		}

		for (int i = 0; i < lerroak.size(); i++) {
			String[] datuak = lerroak.get(i).split(";");
			if (datuak.length >= 3 && datuak[0].equalsIgnoreCase(bilatua)) {
				System.out.print(AMARILLO + " [?] Ziur zaude '" + datuak[0] + "' ezabatu nahi duzula? (B/E): " + RESET);
				String erantzuna = sc.nextLine().trim();

				if (erantzuna.equalsIgnoreCase("B")) {
					lerroak.remove(i);
					gordeFitxategia(lerroak);
					System.out.println(VERDE + NEGRITA + " [OK] Erabiltzailea ezabatu da." + RESET);
				} else {
					System.out.println(AMARILLO + " [i] Ekintza bertan behera utzi da." + RESET);
				}
				return;
			}
		}

		System.out.println(ROJO + NEGRITA + " [!] Ez da aurkitu '" + bilatua + "' erabiltzailea." + RESET);
	}

	private static ArrayList<String> irakurriFitxategia() {
		ArrayList<String> lerroak = new ArrayList<>();
		File fitxategia = new File(ARCHIVO_DATOS);
		if (!fitxategia.exists()) {
			return lerroak;
		}

		try (BufferedReader br = new BufferedReader(new FileReader(fitxategia))) {
			String lerroa;
			while ((lerroa = br.readLine()) != null) {
				if (!lerroa.trim().isEmpty()) {
					lerroak.add(lerroa);
				}
			}
		} catch (IOException e) {
			System.out.println(ROJO + " [!] Errorea datos.dat irakurtzean: " + e.getMessage() + RESET);
		}
		return lerroak;
	}

	private static void gordeFitxategia(ArrayList<String> lerroak) {
		try (FileWriter fw = new FileWriter(ARCHIVO_DATOS, false);
			 BufferedWriter bw = new BufferedWriter(fw);
			 PrintWriter pw = new PrintWriter(bw)) {

			for (String lerroa : lerroak) {
				pw.println(lerroa);
			}
		} catch (IOException e) {
			System.out.println(ROJO + " [!] Errorea datos.dat gordetzean: " + e.getMessage() + RESET);
		}
	}
}