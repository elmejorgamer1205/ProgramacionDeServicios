package practicas.red.eco;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClienteEco {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        try (Socket socket = new Socket(host, 5000);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
             Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.println("Conectado a " + host + ":5000. Escribe FIN para terminar.");
            while (teclado.hasNextLine()) {
                String mensaje = teclado.nextLine();
                salida.println(mensaje);
                String respuesta = entrada.readLine();
                if (respuesta == null) break;
                System.out.println(respuesta);
                if (mensaje.equalsIgnoreCase("FIN")) break;
            }
        } catch (Exception e) {
            System.err.println("Error en ClienteEco: " + e.getMessage());
        }
    }
}
