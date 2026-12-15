package LogIn;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import Metodoak.LoggerUtil;
import UsersInterface.AdminUserCMD;
import UsersInterface.NormalUserCMD;

public class Main_LogIn {
// Los códigos de error existen en la vida real XD
    //private static final String ARCHIVO_DATOS = "datos.dat";
	private static final String ARCHIVO_DATOS = obtenerRutaDatos();
    private static final String ADMIN_USER = "NotchAdmin";
    private static final String ADMIN_PASS = "AWSD";
    private static final String ADMIN_CODE = "AWSD";
    
    private static String obtenerRutaDatos() {
        try {
            File jarDir = new File(Main_LogIn.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
            return new File(jarDir, "datos.dat").getAbsolutePath();
        } catch (Exception e) {
            return "datos.dat";
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        asegurarArchivoDatos();

        int opcion = -1;
        while (opcion != 0) {
            System.out.println("=========================================");
            System.out.println("                CyberZone                ");
            System.out.println("=========================================");
            System.out.println("1. Saioa Hasi");
            System.out.println("2. Kontu berri bat sortu");
            System.out.println("0. Itxi");
            System.out.print("Zure Aukera: ");

            String entrada = sc.nextLine().trim();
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
                LoggerUtil.guardarLog(ADMIN_USER, "Administrador");
                AdminUserCMD.iniciar(sc);
            } else {
                System.out.println("[!] Egiaztapen-kode okerra.");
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

        if (usuario.equalsIgnoreCase(ADMIN_USER) || usuarioExiste(usuario)) {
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
        if (!archivoExterno.exists()) {
            try (InputStream in = Main_LogIn.class.getResourceAsStream("/datos_base.dat")) {
                if (in != null) {
                    Files.copy(in, archivoExterno.toPath());
                } else {
                    archivoExterno.createNewFile();
                }
            } catch (IOException e) {
                System.out.println("[!] 1336 The necessary file could not be created / El archivo necesario no se a podido crear " + ARCHIVO_DATOS);
            }
        }
    }
}