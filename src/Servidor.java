
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;


public class Servidor {

    public static void main(String[] args) {
       int puerto = 5001;
       
       try{
           
            ServerSocket servidor = new ServerSocket(puerto);
            System.out.println("Servidor iniciado. Esperando cliente...");

            Socket socket = servidor.accept();
            System.out.println("Cliente conectado desde: " + socket.getInetAddress());

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {
                System.out.println("Cliente dice: " + mensaje);

                if (mensaje.equalsIgnoreCase("salir")) {
                    salida.println("Conexion finalizada.");
                    break;
                } else {
                    salida.println("Servidor recibio: " + mensaje);
                }
            }

            entrada.close();
            salida.close();
            socket.close();
            servidor.close();

            System.out.println("Servidor cerrado.");
           
       }catch(IOException e){
           System.out.println("Error en el servidor"+e.getMessage());
       }
    }
    
}
