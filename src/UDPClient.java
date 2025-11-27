import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try {
            clientSocket = new DatagramSocket();
            InetAddress IPAddress = InetAddress.getByName("localhost");
            Scanner sc = new Scanner(System.in);

            String operacion; // Variable para controlar la salida

            do {
                // Pedir operación al usuario
                System.out.print("Operación (SUMA o RESTA, o EXIT para salir): ");
                operacion = sc.nextLine();

                if (!operacion.equalsIgnoreCase("EXIT")) {
                    // Pedir numeros
                    System.out.print("Primer número: ");
                    int num1 = sc.nextInt();
                    System.out.print("Segundo número: ");
                    int num2 = sc.nextInt();
                    sc.nextLine(); // limpiar buffer

                    // Construir mensaje en formato OPERACION:num1:num2
                    String mensaje = operacion + ":" + num1 + ":" + num2;
                    byte[] sendData = mensaje.getBytes();

                    // Enviar mensaje al servidor
                    DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, 9876);
                    clientSocket.send(sendPacket);

                    // Recibir respuesta del servidor
                    byte[] buffer = new byte[1024];
                    DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
                    clientSocket.receive(receivePacket);

                    String respuesta = new String(receivePacket.getData(), 0, receivePacket.getLength());
                    System.out.println("Respuesta del servidor: " + respuesta);
                } else {
                    // Enviar EXIT al servidor para que cierre
                    byte[] sendData = operacion.getBytes();
                    DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, 9876);
                    clientSocket.send(sendPacket);
                }
            } while (!operacion.equalsIgnoreCase("EXIT"));
            System.out.println("Saliendo del programa.");
            clientSocket.close();
        } catch (IOException e) {
            System.err.println("Error en el cliente: " + e.getMessage());
        } finally {
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }
        }
    }
}
