package Metodoak;

public class LimpiarConsola {
	/**
	 * Kontsolako pantaila garbitzen du detektatutako sistema eragilearen arabera
	 * (Windows edo Unix-en oinarritua).
	 */
	public static void limpiarConsola() {
		try {
			if (System.getProperty("os.name").contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} else {
				new ProcessBuilder("clear").inheritIO().start().waitFor();
			}
		} catch (Exception e) {
			// Sistemako komandoak exekutatzean akatsa gertatuz gero, hainbat lerro gehitzen ditu garbiketa simulatzeko
			System.out.println("\n\n");
		}
	}

}
