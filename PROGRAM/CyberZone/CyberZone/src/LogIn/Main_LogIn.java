package LogIn;
	// curl ascii.live/rick
	import java.io.*;
	
	import java.nio.file.*;
	import java.util.*;
	
	import Metodoak.LoggerUtil;
	import Metodoak.LimpiarConsola;
	
	import NormalUser.NormalUser;
	import UsersInterface.AdminUserCMD;
	import UsersInterface.NormalUserCMD;
	
	public class Main_LogIn {
	// Los códigos de error existen en la vida real XD
	    //private static final String ARCHIVO_DATOS = "datos.dat";
		private static final String ARCHIVO_DATOS = obtenerRutaDatos();
	    /*private static final String ADMIN_USER = "NotchAdmin";
	    private static final String ADMIN_PASS = "AWSD";
	    private static final String ADMIN_CODE = "AWSD";*/
	    private static final String ADMIN_USER = "a";
	    private static final String ADMIN_PASS = "a";
	    private static final String ADMIN_CODE = "a";
	
	    
	    
	    private static String obtenerRutaDatos() {
	        try {
	            File jarDir = new File(Main_LogIn.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
	            return new File(jarDir, "datos.dat").getAbsolutePath();
	        } catch (Exception e) {
	            return "datos.dat";
	        }
	    }
	
	
	    public static void main(String[] args) {
	    	
			final String CYBERPUNK_2077 = "\u001B[38;2;246;223;47m";
			final String RESET    = "\u001B[0m";
			final String CYAN     = "\u001B[36m";
			final String MAGENTA  = "\u001B[35m";
			final String VERDE    = "\u001B[32m";
			final String AMARILLO = "\u001B[33m";
			final String ROJO     = "\u001B[31m";
			final String NEGRITA  = "\u001B[1m";
			
	        Scanner sc = new Scanner(System.in);
	        asegurarArchivoDatos();
	
	        int opcion = -1;
	        while (opcion != 0) {
	        	int ancho = 46;
	            String bordeDoble = "═".repeat(ancho);
	            String bordeSimple = "─".repeat(ancho);
	
	            System.out.println();
	            System.out.println(CYAN + "╔" + bordeDoble + "╗" + RESET);
	            System.out.printf(CYAN + "║" + CYBERPUNK_2077 + NEGRITA + "%-" + ancho + "s" + RESET + CYAN + "║%n" + RESET, "  // CYBERZONE :: TERMINAL");
	            System.out.println(CYAN + "╠" + bordeDoble + "╣" + RESET);
	            System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + VERDE + "[1]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "Saioa Hasi");
	            System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + AMARILLO + "[2]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "Kontu berri bat sortu");
	            System.out.println(CYAN + "╠" + bordeSimple + "╣" + RESET);
	            System.out.printf(CYAN + "║" + RESET + MAGENTA + "  » " + RESET + ROJO + "[0]" + RESET + "  %-" + (ancho - 9) + "s" + CYAN + "║%n" + RESET, "Itxi");
	            System.out.println(CYAN + "╚" + bordeDoble + "╝" + RESET);
	            System.out.print(MAGENTA + "  » " + RESET + NEGRITA + "Zure Aukera: " + RESET);
	
	            String entrada = sc.nextLine().trim();
	            LimpiarConsola.limpiarConsola();
	            switch (entrada) {
	                case "1":
	                    iniciarSesion(sc);
	                    break;
	                case "2":
	                    crearCuenta(sc);
	                    break;
	                case "0":
	                    opcion = 0;
	                    System.out.println("Programa Ixten hari da...");
	                    break;
	                default:
	                    System.out.println("[!] Aukera Txarra. Saiatu Berriro.");
	            }
	        }
	        sc.close();
	    }
	
	    private static void iniciarSesion(Scanner sc) {
	        System.out.println("---{ Saioa Hasi }---");
	        System.out.print("Erabiltzailea: ");
	        String usuarioIngresado = sc.nextLine().trim();
	
	        System.out.print("Pasahitza: ");
	        String passIngresada = sc.nextLine().trim();
	        LimpiarConsola.limpiarConsola();
	
	        if (usuarioIngresado.isEmpty() || passIngresada.isEmpty()) {
	            System.out.println("[!] Erabiltzaile-izena eta pasahitza ezin dira hutsik egon.");
	            return;
	        }
	
	        // =========================================================
	        // MODO ADMINISTRADOR UwU
	        // =========================================================
	        if (usuarioIngresado.equals(ADMIN_USER)) {
	            if (!passIngresada.equals(ADMIN_PASS)) {
	                System.out.println("[!] Kredentzial okerrak.");
	                return;
	            }
	
	            System.out.print("Sarbide mugatua. Sartu egiaztapen-kodea: ");
	            String codigo = sc.nextLine().trim();
	
	            if (codigo.equals(ADMIN_CODE)) {
	                AdminUserCMD.iniciar(sc);
	                
	            } else {
	                System.out.println("[!] Egiaztapen-kode okerra.");
	                LoggerUtil.guardarAlertaAdmin();
	            }
	            return;
	        }
	
	        // =========================================================
	        // MODO USUARIO NORMAL UwU
	        // =========================================================
	        try {
	            List<String> lineas = Files.readAllLines(Paths.get(ARCHIVO_DATOS));
	
	            for (String linea : lineas) {
	                if (linea.trim().isEmpty()) continue;
	
	                String[] datos = linea.split(";");
	                if (datos.length < 3) continue;
	
	                String userGuardado = datos[0];
	                String passGuardada = datos[1];
	                String nombreGuardado = datos[2];
	
	                if (usuarioIngresado.equals(userGuardado) && passIngresada.equals(passGuardada)) {
	                    LoggerUtil.guardarLog(userGuardado, nombreGuardado);
	                    NormalUser.ZurePerfila profila = new NormalUser.PuntuakTrukatu(100, "Aktiboa");
	                    int geratzenDirenPuntuak = profila.puntuakTrukatu(30, profila.getEgoera());
	                    System.out.println("Geratzen diren puntuak: " + geratzenDirenPuntuak);
	                    NormalUserCMD.iniciar(sc, userGuardado, nombreGuardado);
	                    return;
	                }
	            }
	
	            System.out.println("[!] Kredentzial okerrak.");
	
	        } catch (IOException e) {
	            System.out.println("[!] 404 Not Found / Archivo no encontrado " + ARCHIVO_DATOS);
	        }
	    }
	
	    private static void crearCuenta(Scanner sc) {
	        System.out.println("\n---{ KONTU BERRI BAT SORTU }---");
	        System.out.print("Izen Abizenak: ");
	        String nombre = sc.nextLine().trim();
	
	        System.out.print("Erabiltzaile Izena: ");
	        String usuario = sc.nextLine().trim();
	
	        System.out.print("Pasahitza: ");
	        String password = sc.nextLine().trim();
	
	        if (nombre.isEmpty() || usuario.isEmpty() || password.isEmpty()) {
	            System.out.println("[!] Eremu guztiak bete behar dira.");
	            return;
	        }
	
	        if (nombre.contains(";") || usuario.contains(";") || password.contains(";")) {
	            System.out.println("[!] Ez da onartzen ';' karakterea datuetan erabiltzea.");
	            return;
	        }
	
	        if (usuario.equals(ADMIN_USER) || usuarioExiste(usuario)) {
	            System.out.println("[!] Erabiltzaile-izen hori dagoeneko existitzen da. Aukeratu beste bat, mesedez.");
	            return;
	        }
	
	        try (FileWriter fw = new FileWriter(ARCHIVO_DATOS, true);
	             BufferedWriter bw = new BufferedWriter(fw);
	             PrintWriter pw = new PrintWriter(bw)) {
	
	            bw.write(usuario + ";" + password + ";" + nombre);
	            bw.newLine();
	            System.out.println("[OK] Kontua behar bezala sortu da. Orain saioa hasi dezakezu.");
	
	        } catch (IOException e) {
	            System.out.println("[!] 400 (invalid_request) The account was not created correctly / La cuenta no se a creado correctamente. " + e.getMessage());
	        }
	    }
	
	    private static boolean usuarioExiste(String usuarioBuscado) {
	        try {
	            List<String> lineas = Files.readAllLines(Paths.get(ARCHIVO_DATOS));
	            for (String linea : lineas) {
	                String[] datos = linea.split(";");
	                if (datos.length > 0 && datos[0].equalsIgnoreCase(usuarioBuscado)) {
	                    return true;
	                }
	            }
	        } catch (IOException e) {
	            return false;
	        }
	        return false;
	    }
	
	    private static void asegurarArchivoDatos() {
	        File archivoExterno = new File(ARCHIVO_DATOS);
	
	        if (!archivoExterno.exists() || archivoExterno.length() == 0) {
	            InputStream in = Main_LogIn.class.getResourceAsStream("/LogIn/datos_base.dat");
	            if (in == null) {
	                in = Main_LogIn.class.getResourceAsStream("/datos_base.dat");
	            }
	            if (in == null) {
	                in = Main_LogIn.class.getClassLoader().getResourceAsStream("datos_base.dat");
	            }
	
	            if (in != null) {
	                try (BufferedReader br = new BufferedReader(new InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8));
	                     BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(archivoExterno), java.nio.charset.StandardCharsets.UTF_8))) {
	
	                    String linea;
	                    while ((linea = br.readLine()) != null) {
	                        if (!linea.trim().isEmpty()) {
	                            bw.write(linea);
	                            bw.newLine();
	                        }
	                    }
	                } catch (IOException e) {
	                    System.out.println("[!] 1336 The necessary file could not be created / El archivo necesario no se a podido crear " + ARCHIVO_DATOS);
	                }
	            } else {
	                System.out.println("[!] Aviso: 'datos_base.dat' ez da JAR barruan aurkitu. 'datos.dat' huts bat sortuko da.");
	                try {
	                    archivoExterno.createNewFile();
	                } catch (IOException e) {
	                    System.out.println("[!] 1336 The necessary file could not be created / El archivo necesario no se a podido crear " + ARCHIVO_DATOS);
	                }
	            }
	        }
	    }
	}