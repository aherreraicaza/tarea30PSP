import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {
    public static void main(String[] args) throws IOException {
        ExecutorService pool = Executors.newFixedThreadPool(10);
        int contador = 0;
        Record record = new Record();

        try (ServerSocket servidor = new ServerSocket(5002)) {
            System.out.println("Esperando en el puerto 5002");
            while (true) {
                Socket cliente = servidor.accept();
                contador++;
                pool.execute(new ManejadorCliente(cliente, contador, record));
            }
        }
    }
}
