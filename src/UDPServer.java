import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer {
    public static void main(String[] args) {
        DatagramSocket serverSocket = null;
        try {
            serverSocket = new DatagramSocket(9876);
            // Crear socket UDP en el puerto 9876
            System.out.println("Servidor UDP escuchando en el puerto 9876...");

            byte[] buffer = new byte[1024];
            String mensaje;

            do {
                // Preparar paquete para recibir datos
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                serverSocket.receive(packet);

                // Convertir los datos recibidos a String
                mensaje = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Mensaje recibido: " + mensaje);

                String respuesta;

                if (!mensaje.equalsIgnoreCase("EXIT")) {
                    try {
                        String[] partes = mensaje.split(":");
                        String operacion = partes[0];
                        int num1 = Integer.parseInt(partes[1]);
                        int num2 = Integer.parseInt(partes[2]);

                        int resultado = 0;

                        // Operaciones
                        if (operacion.equalsIgnoreCase("SUMA")) {
                            resultado = num1 + num2;
                            respuesta = "Resultado: " + resultado;
                        } else if (operacion.equalsIgnoreCase("RESTA")) {
                            resultado = num1 - num2;
                            respuesta = "Resultado: " + resultado;
                        } else {
                            respuesta = "Error: operación no válida";
                        }
                    } catch (NumberFormatException e) {
                        // Control de errores de formato o números inválidos
                        respuesta = "Error: formato incorrecto";
                    }

                    // Enviar respuesta al cliente
                    byte[] sendData = respuesta.getBytes();
                    DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, packet.getAddress(), packet.getPort());
                    serverSocket.send(sendPacket);
                }
            } while (!mensaje.equalsIgnoreCase("EXIT"));
            System.out.println("Cliente ha salido. Cerrando servidor...");
            serverSocket.close();
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        } finally {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        }
    }
}
