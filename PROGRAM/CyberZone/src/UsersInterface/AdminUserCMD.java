package UsersInterface;

import java.util.Scanner;

import Metodoak.LimpiarConsola;
import Metodoak.LoggerUtil;
import Metodoak.MENUAK;

public class AdminUserCMD {

	public static void iniciar(Scanner sc) {
		// TODO Auto-generated method stub
		
        final String CYBERPUNK_2077 = "\u001B[38;5;226m";
		final String RESET          = "\u001B[0m";
        final String CYAN           = "\u001B[36m";
        final String MAGENTA        = "\u001B[35m";
        final String VERDE          = "\u001B[32m";
        final String AMARILLO       = "\u001B[33m";
        final String ROJO           = "\u001B[31m";
        final String NEGRITA        = "\u001B[1m";
		
		int opcion = -1;
		while (opcion !=0) {
			int ancho = 46;
			String bordeDoble = "═".repeat(ancho);
            String bordeSimple = "─".repeat(ancho);
			
			System.out.println();
            System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
            System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, "  // CYBERZONE :: TERMINAL ADMIN");
            System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
            System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + VERDE + "[1]" + RESET + "  %-" + (ancho - 13) + "s" + CYAN + "[+] " + "║%n" + RESET, "Produktuak");
            System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + VERDE + "[2]" + RESET + "  %-" + (ancho - 13) + "s" + CYAN + "[+] " + "║%n" + RESET, "Erabiltzaileak");
            System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + AMARILLO + "[3]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "LogIn Historiala");
            System.out.println(CYAN + "╟" + bordeSimple + "╢" + RESET);
            System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + ROJO + "[0]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "Saioa itxi");
            System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
            System.out.print(MAGENTA + "  » " + RESET + NEGRITA + "Zure Aukera: " + RESET);
            
            String entrada = sc.nextLine().trim();
            LimpiarConsola.limpiarConsola();
            
            switch (entrada) {
            case "1":
            	MENUAK.menu1();
                break;
            case "2":
            	MENUAK.menu2();
                break;
            case "3":
            	LoggerUtil.mostrarLog();
            	System.out.print(MAGENTA + "\n  » " + RESET + "Sakatu ENTER atzera egiteko...");
            	sc.nextLine();
            	LimpiarConsola.limpiarConsola();
            	break;
            case "0":
                opcion = 0;
                break;
            default:
                System.out.println("[!] Aukera Txarra. Saiatu Berriro.");
            }
		}
	}

}



/*int opcion = -1;
while (opcion !=0) {
	System.out.println("=========================================");
	System.out.println("PRODUKTO MOTA");
    System.out.println("=========================================");
    System.out.println("1. Bideojokoa");
    System.out.println("2. Kontzola");
    System.out.println("3. Osagarriak");
    System.out.println("0. Atzera");
    System.out.print("Zure Aukera: ");*/
