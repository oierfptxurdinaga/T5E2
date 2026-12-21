package NormalUser;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner teklatua = new Scanner(System.in);
		
		int aukera = teklatua.nextInt();
		
		do {
			
			System.out.println("=========================================");
			System.out.println("   ONGI ETORRI, ERABILTZAILE BERRI BAT ZARA");
            System.out.println("=========================================");
            System.out.println("1. Zure Perfila");
            System.out.println("2. CyberZone Denda");
            System.out.println("3. Puntuak Trukatu");
            System.out.println("0. Saioa itxi");
            System.out.print("Zure Aukera: ");
			
		} while(aukera != 0);
		
		
		
		
	}

}