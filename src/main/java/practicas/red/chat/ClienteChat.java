package practicas.red.chat;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClienteChat {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        try (Socket socket = new Socket(host, 5002);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
             Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.print("Nick: ");
            if (!teclado.hasNextLine()) return;
            salida.println("NICK;" + teclado.nextLine().trim());
            Thread lector = new Thread(() -> {
                try {
                    String mensaje;
                    while ((mensaje = entrada.readLine()) != null) System.out.println(mensaje);
                } catch (Exception e) {
                    if (!socket.isClosed()) System.err.println("Conexión de lectura cerrada: " + e.getMessage());
                }
            }, "LectorChat");
            lector.setDaemon(true);
            lector.start();
            System.out.println("Escribe mensajes; /salir para terminar.");
            while (teclado.hasNextLine()) {
                String mensaje = teclado.nextLine();
                salida.println(mensaje);
                if (mensaje.equals("/salir")) break;
            }
        } catch (Exception e) {
            System.err.println("Error en ClienteChat: " + e.getMessage());
        }
    }
}
