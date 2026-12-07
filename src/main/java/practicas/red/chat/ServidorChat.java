package practicas.red.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ServidorChat {
    private static final int PUERTO = 5002;
    private static final Set<ManejadorCliente> CLIENTES = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("ServidorChat escuchando en el puerto " + PUERTO);
            while (true) {
                Socket socket = servidor.accept();
                ManejadorCliente manejador = new ManejadorCliente(socket);
                new Thread(manejador, "Cliente-" + socket.getPort()).start();
            }
        } catch (IOException e) {
            System.err.println("Error en ServidorChat: " + e.getMessage());
        }
    }

    private static void difundir(String mensaje, ManejadorCliente emisor) {
        for (ManejadorCliente cliente : CLIENTES) {
            if (cliente != emisor) cliente.enviar(mensaje);
        }
    }

    private static final class ManejadorCliente implements Runnable {
        private final Socket socket;
        private PrintWriter salida;
        private String nick = "usuario";

        private ManejadorCliente(Socket socket) { this.socket = socket; }

        private synchronized void enviar(String mensaje) {
            if (salida != null) { salida.println(mensaje); salida.flush(); }
        }

        @Override public void run() {
            boolean unido = false;
            try (Socket s = socket;
                 BufferedReader entrada = new BufferedReader(new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8))) {
                salida = new PrintWriter(s.getOutputStream(), true, StandardCharsets.UTF_8);
                String inicio = entrada.readLine();
                if (inicio == null || !inicio.startsWith("NICK;") || inicio.substring(5).isBlank()) {
                    enviar("ERROR;Debes iniciar con NICK;nombre");
                    return;
                }
                nick = inicio.substring(5).trim();
                CLIENTES.add(this);
                unido = true;
                difundir("[*] " + nick + " se ha unido al chat", this);
                String mensaje;
                while ((mensaje = entrada.readLine()) != null) {
                    if (mensaje.equals("/salir")) break;
                    difundir("[" + nick + "]: " + mensaje, this);
                }
            } catch (IOException e) {
                System.err.println("Conexión con " + nick + " finalizada: " + e.getMessage());
            } finally {
                if (unido) {
                    CLIENTES.remove(this);
                    difundir("[*] " + nick + " ha salido del chat", this);
                }
            }
        }
    }
}
