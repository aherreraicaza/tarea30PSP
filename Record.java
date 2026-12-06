public class Record {
    private int intentos = Integer.MAX_VALUE;
    private String nombre = null;

    public synchronized void actualizar(int intentos, String nombre) {
        if (intentos < this.intentos) {
            this.intentos = intentos;
            this.nombre = nombre;
        }
    }

    public synchronized String consultar() {
        if (nombre == null) {
            return "OK Todavía no hay récord";
        }
        return "OK Récord: " + intentos + " intentos (" + nombre + ")";
    }
}
