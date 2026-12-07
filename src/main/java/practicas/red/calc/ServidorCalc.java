package practicas.red.calc;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class ServidorCalc {
    private static final int PUERTO = 5001;

    public static void main(String[] args) {
        byte[] buffer = new byte[2048];
        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {
            System.out.println("ServidorCalc UDP escuchando en el puerto " + PUERTO);
            while (true) {
                DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);
                socket.receive(peticion);
                String trama = new String(peticion.getData(), peticion.getOffset(), peticion.getLength(), StandardCharsets.UTF_8);
                byte[] datos = procesar(trama).getBytes(StandardCharsets.UTF_8);
                socket.send(new DatagramPacket(datos, datos.length, peticion.getAddress(), peticion.getPort()));
            }
        } catch (Exception e) {
            System.err.println("Error en ServidorCalc: " + e.getMessage());
        }
    }

    static String procesar(String trama) {
        String[] campos = trama.trim().split(";", -1);
        if (campos.length != 3) return "ERROR;formato_incorrecto_Use_OPERACION;numero;numero";
        try {
            double a = Double.parseDouble(campos[1].trim());
            double b = Double.parseDouble(campos[2].trim());
            double resultado;
            switch (campos[0].trim().toUpperCase()) {
                case "SUMA" -> resultado = a + b;
                case "RESTA" -> resultado = a - b;
                case "MULT" -> resultado = a * b;
                case "DIV" -> {
                    if (b == 0.0) return "ERROR;division_por_cero";
                    resultado = a / b;
                }
                default -> { return "ERROR;operacion_no_soportada"; }
            }
            return "OK;" + resultado;
        } catch (NumberFormatException e) {
            return "ERROR;operandos_no_numericos";
        }
    }
}
