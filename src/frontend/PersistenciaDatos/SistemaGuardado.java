package frontend.PersistenciaDatos;

public class SistemaGuardado {

    private final String nombre;
    private final double[][] matriz;

    public SistemaGuardado(String nombre, double[][] matriz){
        this.nombre = nombre;
        this.matriz = matriz;
    }

    public String getNombre() {
        return nombre;
    }

    public double[][] getMatriz() {
        return matriz;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
