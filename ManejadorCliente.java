import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class ManejadorCliente implements Runnable {
    private Socket cliente;
    private int id;

    public ManejadorCliente(Socket cliente, int id) {
        this.cliente = cliente;
        this.id = id;
    }

    @Override
    public void run() {
        Random aleatorio = new Random();
        System.out.println("[Cliente " + id + "] Conectado");
        try (Socket s = cliente;
             BufferedReader entrada = new BufferedReader(new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8), true)) {
            int secreto = aleatorio.nextInt(100) + 1;
            int intentos = 0;
            String linea;
            while ((linea = entrada.readLine()) != null) {
                String texto = linea.trim();
                System.out.println("[Cliente " + id + "] " + texto);
                if (texto.equalsIgnoreCase("ADIOS")) {
                    salida.println("OK Hasta luego");
                    break;
                }
                try {
                    int numero = Integer.parseInt(texto);
                    if (numero < 1 || numero > 100) throw new NumberFormatException();
                    intentos++;
                    if (numero < secreto) {
                        salida.println("MAYOR");
                    } else if (numero > secreto) {
                        salida.println("MENOR");
                    } else {
                        salida.println("ACIERTO en " + intentos + " intentos");
                        System.out.println("[Cliente " + id + "] Acertó en " + intentos + " intentos");
                        secreto = aleatorio.nextInt(100) + 1;
                        intentos = 0;
                    }
                } catch (NumberFormatException e) {
                    salida.println("ERR Comando no válido");
                }
            }
        } catch (IOException e) {
            System.out.println("[Cliente " + id + "] Cliente desconectado");
        } finally {
            System.out.println("[Cliente " + id + "] Conexión cerrada");
        }
    }
}
