package practicas.red.eco;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ServidorEco {
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("ServidorEco escuchando en el puerto " + PUERTO);
            while (true) {
                try (Socket cliente = servidor.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));
                     PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true, StandardCharsets.UTF_8)) {
                    System.out.printf("Cliente conectado: %s:%d%n", cliente.getInetAddress().getHostAddress(), cliente.getPort());
                    String mensaje;
                    while ((mensaje = entrada.readLine()) != null) {
                        salida.println("[" + mensaje.length() + " chars] " + mensaje.toUpperCase());
                        if (mensaje.equalsIgnoreCase("FIN")) break;
                    }
                    System.out.println("Conexión cerrada.");
                } catch (IOException e) {
                    System.err.println("Error atendiendo cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo iniciar ServidorEco: " + e.getMessage());
        }
    }
}
