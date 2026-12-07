package practicas.red.calc;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClienteCalc {
    private static final int PUERTO = 5001;

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        try (Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8);
             DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(3000);
            InetAddress direccion = InetAddress.getByName(host);
            while (true) {
                System.out.println("\n1) SUMA  2) RESTA  3) MULT  4) DIV  0) Salir");
                System.out.print("Opción: ");
                if (!teclado.hasNextLine()) break;
                String opcion = teclado.nextLine().trim();
                if (opcion.equals("0")) break;
                String operacion = switch (opcion) {
                    case "1" -> "SUMA"; case "2" -> "RESTA"; case "3" -> "MULT"; case "4" -> "DIV";
                    default -> null;
                };
                if (operacion == null) { System.out.println("Opción no válida."); continue; }
                System.out.print("Operando 1: ");
                String a = teclado.nextLine().trim();
                System.out.print("Operando 2: ");
                String b = teclado.nextLine().trim();
                byte[] datos = (operacion + ";" + a + ";" + b).getBytes(StandardCharsets.UTF_8);
                socket.send(new DatagramPacket(datos, datos.length, direccion, PUERTO));
                try {
                    byte[] respuesta = new byte[2048];
                    DatagramPacket paquete = new DatagramPacket(respuesta, respuesta.length);
                    socket.receive(paquete);
                    String[] campos = new String(paquete.getData(), paquete.getOffset(), paquete.getLength(), StandardCharsets.UTF_8).split(";", 2);
                    if (campos.length == 2 && campos[0].equals("OK")) System.out.println("Resultado: " + campos[1]);
                    else System.out.println("Error del servidor: " + (campos.length > 1 ? campos[1] : "respuesta inválida"));
                } catch (SocketTimeoutException e) {
                    System.out.println("El servidor no respondió en 3 segundos.");
                }
            }
        } catch (Exception e) {
            System.err.println("Error en ClienteCalc: " + e.getMessage());
        }
    }
}
