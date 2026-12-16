package UsersInterface;

import java.util.Scanner;

import Metodoak.LimpiarConsola;

public class NormalUserCMD {
	

	public static void iniciar(Scanner sc, String userGuardado, String nombreGuardado) {
		// TODO Auto-generated method stub
		
		final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
		final String RESET    = "\u001B[0m";
		final String CYAN     = "\u001B[36m";
		final String MAGENTA  = "\u001B[35m";
		final String VERDE    = "\u001B[32m";
		final String AMARILLO = "\u001B[33m";
		final String ROJO     = "\u001B[31m";
		final String NEGRITA  = "\u001B[1m";
		
		int opcion = -1;
		while (opcion != 0) {
		    String saludo = "ONGI ETORRI, " + nombreGuardado.toUpperCase() + " (@" + userGuardado + ")";
		    int ancho = Math.max(46, saludo.length() + 4);
		    String bordeDoble = "═".repeat(ancho);
		    String bordeSimple = "─".repeat(ancho);

		    System.out.println();
		    System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
		    System.out.printf(CYAN + "║" + RESET + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, "  // CYBERZONE :: TERMINAL");
		    System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
		    System.out.printf(CYAN + "║" + RESET + "  " + NEGRITA + "%-" + (ancho - 2) + "s" + RESET + CYAN + "║%n" + RESET, saludo);
		    System.out.println(CYAN + "╠" + bordeSimple + "╣" + RESET);
		    System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + VERDE + "[1]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "Zure Perfila");
		    System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + VERDE + "[2]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "CyberZone Denda");
		    System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + AMARILLO + "[3]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "Puntuak Trukatu");
		    System.out.println(CYAN + "╠" + bordeSimple + "╣" + RESET);
		    System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + ROJO + "[0]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "Saioa itxi");
		    System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
		    System.out.print(MAGENTA + "  » " + RESET + NEGRITA + "Zure Aukera: " + RESET);
		    
		/*int opcion = -1;
		while (opcion !=0) {
			System.out.println("=========================================");
			System.out.println("   ONGI ETORRI, " + nombreGuardado.toUpperCase() + " (@" + userGuardado + ")");
            System.out.println("=========================================");
            System.out.println("1. Zure Perfila");
            System.out.println("2. CyberZone Denda");
            System.out.println("3. Puntuak Trukatu");
            System.out.println("0. Saioa itxi");
            System.out.print("Zure Aukera: ");*/

            String entrada = sc.nextLine().trim();
            LimpiarConsola.limpiarConsola();
            switch (entrada) {
                case "1":
                    break;
                case "2":
                    break;
                case "3":
                	break;
                case "0":
                    opcion = 0;
                    System.out.println("Programa Ixten hari da...");
                    break;
                default:
                    System.out.println("[!] Aukera Txarra. Saiatu Berriro.");
            }
		}
	}

}
