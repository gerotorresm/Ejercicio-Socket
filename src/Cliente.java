import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 5001;

        try {
            Socket socket = new Socket(host, puerto);
            System.out.println("Conectado al servidor");

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            Scanner teclado = new Scanner(System.in);

            String mensaje;

            while (true) {
                System.out.print("Escribi un mensaje: ");
                mensaje = teclado.nextLine();

                salida.println(mensaje);

                if (mensaje.equalsIgnoreCase("salir")) {
                    break;
                }

                String respuesta = entrada.readLine();
                System.out.println("Servidor responde: " + respuesta);
            }

            entrada.close();
            salida.close();
            socket.close();
            teclado.close();

            System.out.println("Cliente desconectado.");

        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}
