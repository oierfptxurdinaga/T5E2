package Metodoak;

import java.util.Scanner;

public class MENUAK {

	private static final Scanner sc = new Scanner(System.in);

	private static final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
	private static final String RESET          = "\u001B[0m";
	private static final String CYAN           = "\u001B[36m";
	private static final String MAGENTA        = "\u001B[35m";
	private static final String VERDE          = "\u001B[32m";
	private static final String AMARILLO       = "\u001B[33m";
	private static final String ROJO           = "\u001B[31m";
	private static final String NEGRITA        = "\u001B[1m";

	public static void menu1() {
		int opcion = -1;
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		while (opcion != 0) {
			System.out.println();
			System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
			System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: PRODUKTO MOTA");
			System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[1]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[+] " + "║%n" + RESET, "Videojokoak");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[2]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[+] " + "║%n" + RESET, "Kontzolak");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[3]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[+] " + "║%n" + RESET, "Osagarriak");
			System.out.println(CYAN + "╟" + bordeSimple + "╢" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + ROJO + "[0]" + RESET + " %-" + (ancho - 7) + "s" + CYAN + "║%n" + RESET, "Atzera");
			System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Zure Aukera: " + RESET);

			String entrada = sc.nextLine().trim();
			LimpiarConsola.limpiarConsola();

			switch (entrada) {
				case "1":
					submenuVideojokoak();
					break;
				case "2":
					submenuKontzolak();
					break;
				case "3":
					submenuOsagarriak();
					break;
				case "0":
					opcion = 0;
					break;
				default:
					System.out.println(ROJO + NEGRITA + " [!] Aukera Txarra. Saiatu Berriro." + RESET);
			}
		}
	}

	public static void submenuVideojokoak() {
		int opcion = -1;
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		while (opcion != 0) {
			System.out.println();
			System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
			System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: VIDEOJOKOAK");
			System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[1]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[+] " + "║%n" + RESET, "Videojokoa Gehitu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + AMARILLO + "[2]" + RESET + " %-" + (ancho - 8) + "s" + CYAN + " " + "║%n" + RESET, "Videojokoak Ikusi");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[3]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[*] " + "║%n" + RESET, "Videojokoa Aldatu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[4]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[-] " + "║%n" + RESET, "Videojokoa Ezabatu");
			System.out.println(CYAN + "╟" + bordeSimple + "╢" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + ROJO + "[0]" + RESET + " %-" + (ancho - 7) + "s" + CYAN + "║%n" + RESET, "Atzera");
			System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Zure Aukera: " + RESET);

			String entrada = sc.nextLine().trim();
			LimpiarConsola.limpiarConsola();

			switch (entrada) {
				case "1":
					VideojokoakMetodoak.videojokoaGehitu(sc);
					itxaronEnter();
					break;
				case "2":
					VideojokoakMetodoak.videojokoakIkusi();
					itxaronEnter();
					break;
				case "3":
					VideojokoakMetodoak.videojokoaAldatu(sc);
					itxaronEnter();
					break;
				case "4":
					VideojokoakMetodoak.videojokoaEzabatu(sc);
					itxaronEnter();
					break;
				case "0":
					opcion = 0;
					break;
				default:
					System.out.println(ROJO + NEGRITA + " [!] Aukera Txarra. Saiatu Berriro." + RESET);
			}
		}
	}

	public static void submenuKontzolak() {
		int opcion = -1;
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		while (opcion != 0) {
			System.out.println();
			System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
			System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: KONTZOLAK");
			System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[1]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[+] " + "║%n" + RESET, "Kontzola Gehitu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + AMARILLO + "[2]" + RESET + " %-" + (ancho - 8) + "s" + CYAN + " " + "║%n" + RESET, "Kontzolak Ikusi");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[3]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[*] " + "║%n" + RESET, "Kontzola Aldatu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[4]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[-] " + "║%n" + RESET, "Kontzola Ezabatu");
			System.out.println(CYAN + "╟" + bordeSimple + "╢" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + ROJO + "[0]" + RESET + " %-" + (ancho - 7) + "s" + CYAN + "║%n" + RESET, "Atzera");
			System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Zure Aukera: " + RESET);

			String entrada = sc.nextLine().trim();
			LimpiarConsola.limpiarConsola();

			switch (entrada) {
				case "1":
					KontzolakMetodoak.kontzolaGehitu(sc);
					itxaronEnter();
					break;
				case "2":
					KontzolakMetodoak.kontzolakIkusi();
					itxaronEnter();
					break;
				case "3":
					KontzolakMetodoak.kontzolaAldatu(sc);
					itxaronEnter();
					break;
				case "4":
					KontzolakMetodoak.kontzolaEzabatu(sc);
					itxaronEnter();
					break;
				case "0":
					opcion = 0;
					break;
				default:
					System.out.println(ROJO + NEGRITA + " [!] Aukera Txarra. Saiatu Berriro." + RESET);
			}
		}
	}

	public static void submenuOsagarriak() {
		int opcion = -1;
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		while (opcion != 0) {
			System.out.println();
			System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
			System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: OSAGARRIAK");
			System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[1]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[+] " + "║%n" + RESET, "Osagarria Gehitu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + AMARILLO + "[2]" + RESET + " %-" + (ancho - 8) + "s" + CYAN + " " + "║%n" + RESET, "Osagarriak Ikusi");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[3]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[*] " + "║%n" + RESET, "Osagarria Aldatu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[4]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[-] " + "║%n" + RESET, "Osagarria Ezabatu");
			System.out.println(CYAN + "╟" + bordeSimple + "╢" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + ROJO + "[0]" + RESET + " %-" + (ancho - 7) + "s" + CYAN + "║%n" + RESET, "Atzera");
			System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Zure Aukera: " + RESET);

			String entrada = sc.nextLine().trim();
			LimpiarConsola.limpiarConsola();

			switch (entrada) {
				case "1":
					OsagarriakMetodoak.osagarriaGehitu(sc);
					itxaronEnter();
					break;
				case "2":
					OsagarriakMetodoak.osagarriakIkusi();
					itxaronEnter();
					break;
				case "3":
					OsagarriakMetodoak.osagarriaAldatu(sc);
					itxaronEnter();
					break;
				case "4":
					OsagarriakMetodoak.osagarriaEzabatu(sc);
					itxaronEnter();
					break;
				case "0":
					opcion = 0;
					break;
				default:
					System.out.println(ROJO + NEGRITA + " [!] Aukera Txarra. Saiatu Berriro." + RESET);
			}
		}
	}

	public static void menu2() {
		int opcion = -1;
		int ancho = 46;
		String bordeDoble = "═".repeat(ancho);
		String bordeSimple = "─".repeat(ancho);

		while (opcion != 0) {
			System.out.println();
			System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
			System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, " // CYBERZONE :: ERABILTZAILE KUDEAKETA");
			System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[1]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[+] " + "║%n" + RESET, "Erabiltzailea Sortu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + AMARILLO + "[2]" + RESET + " %-" + (ancho - 8) + "s" + CYAN + " " + "║%n" + RESET, "Erabiltzaileak Ikusi");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[3]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[*] " + "║%n" + RESET, "Erabiltzailea Aldatu");
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + VERDE + "[4]" + RESET + " %-" + (ancho - 11) + "s" + CYAN + "[-] " + "║%n" + RESET, "Erabiltzailea Ezabatu");
			System.out.println(CYAN + "╟" + bordeSimple + "╢" + RESET);
			System.out.printf(CYAN + "║" + RESET + MAGENTA + " » " + RESET + ROJO + "[0]" + RESET + " %-" + (ancho - 7) + "s" + CYAN + "║%n" + RESET, "Atzera");
			System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
			System.out.print(MAGENTA + " » " + RESET + NEGRITA + "Zure Aukera: " + RESET);

			String entrada = sc.nextLine().trim();
			LimpiarConsola.limpiarConsola();

			switch (entrada) {
				case "1":
					ErabiltzaileakMetodoak.erabiltzaileaSortu(sc);
					itxaronEnter();
					break;
				case "2":
					ErabiltzaileakMetodoak.erabiltzaileakIkusi();
					itxaronEnter();
					break;
				case "3":
					ErabiltzaileakMetodoak.erabiltzaileaAldatu(sc);
					itxaronEnter();
					break;
				case "4":
					ErabiltzaileakMetodoak.erabiltzaileaEzabatu(sc);
					itxaronEnter();
					break;
				case "0":
					opcion = 0;
					break;
				default:
					System.out.println(ROJO + NEGRITA + " [!] Aukera Txarra. Saiatu Berriro." + RESET);
			}
		}
	}
	
	private static void itxaronEnter() {
		System.out.print(MAGENTA + "\n » " + RESET + "Sakatu ENTER atzera egiteko...");
		sc.nextLine();
		LimpiarConsola.limpiarConsola();
	}

}