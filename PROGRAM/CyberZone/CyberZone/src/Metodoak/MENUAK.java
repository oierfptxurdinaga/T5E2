package Metodoak;

import java.util.Scanner;

public class MENUAK {
	
	private static final Scanner sc = new Scanner(System.in);	
	
	public static void menu1() {
		
		final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
		final String RESET    = "\u001B[0m";
		final String CYAN     = "\u001B[36m";
		final String MAGENTA  = "\u001B[35m";
		final String VERDE    = "\u001B[32m";
		//final String AMARILLO = "\u001B[33m";
		final String ROJO     = "\u001B[31m";
		final String NEGRITA  = "\u001B[1m";

		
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
                    // Submenu Videojokoak
                    break;
                case "2":
                    // Submenu Kontzolak
                    break;
                case "3":
                    // Submenu Osagarriak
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

		final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
		final String RESET    = "\u001B[0m";
		final String CYAN     = "\u001B[36m";
		final String MAGENTA  = "\u001B[35m";
		final String VERDE    = "\u001B[32m";
		final String AMARILLO = "\u001B[33m";
		final String ROJO     = "\u001B[31m";
		final String NEGRITA  = "\u001B[1m";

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
					// Erabiltzailea Sortu
					break;
				case "2":
					// Erabiltzaileak Ikusi
					break;
				case "3":
					// Erabiltzailea Aldatu
					break;
				case "4":
					// Erabiltzailea Ezabatu
					break;
				case "0":
					opcion = 0;
					break;
				default:
					System.out.println(ROJO + NEGRITA + " [!] Aukera Txarra. Saiatu Berriro." + RESET);
			}
		}
	}

}
