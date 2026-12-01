import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Cliente {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 5002);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            System.out.println("Adivina un número del 1 al 100. Escribe ADIOS para salir.");
            String linea;
            while ((linea = teclado.readLine()) != null) {
                salida.println(linea);
                String respuesta = entrada.readLine();
                if (respuesta == null) break;
                System.out.println(respuesta);
                if (linea.trim().equalsIgnoreCase("ADIOS")) break;
            }
        }
    }
}
