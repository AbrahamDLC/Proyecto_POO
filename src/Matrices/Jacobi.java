package Matrices;

import java.util.ArrayList;

public class Jacobi {

    private static final int MAX_ITERACIONES = 100;
    private static final double TOLERANCIA = 1e-4;

    private double[] solucionFinal;   // última aproximación
    private int iteracionesUsadas;

    public String[] jacobi(double[][] matrizInput) {
        funcionJacobi(matrizInput);

        String[] vectorSolucionStr = new String[solucionFinal.length];
        for (int i = 0; i < solucionFinal.length; i++) {
            vectorSolucionStr[i] = String.format("%.4f", solucionFinal[i]);
        }
        return vectorSolucionStr;
    }

    public boolean estrictaDominante(double[][] matriz) {
        int n = matriz.length;
        for (int i = 0; i < n; i++) {
            double suma = 0;
            for (int j = 0; j < n; j++) {
                if (i != j) suma += Math.abs(matriz[i][j]);
            }
            if (Math.abs(matriz[i][i]) <= suma) return false;
        }
        return true;
    }

    public ArrayList<double[]> funcionJacobi(double[][] A) {
        if (!estrictaDominante(A))
            throw new IllegalArgumentException("La matriz no es estrictamente dominante");

        int n = A.length;

        double[] xAnterior = new double[n];
        double[] xSiguiente = new double[n];

        // Semilla inicial: x_i = b_i / a_ii (Iteración 0)
        for (int i = 0; i < n; i++) {
            xAnterior[i] = A[i][n] / A[i][i];
        }

        ArrayList<double[]> tabla = new ArrayList<>();
        boolean converge = false;
        int iter = 0;
        double errorMax;


        do {
            iter++;

            for (int i = 0; i < n; i++) {
                double suma = A[i][n];
                for (int j = 0; j < n; j++) {
                    if (i != j) {
                        suma -= A[i][j] * xAnterior[j];
                    }
                }
                xSiguiente[i] = suma / A[i][i];
            }

            errorMax = 0.0;
            for (int i = 0; i < n; i++) {
                errorMax = Math.max(errorMax, Math.abs(xSiguiente[i] - xAnterior[i]));
            }

            double[] fila = new double[n + 1];
            System.arraycopy(xSiguiente, 0, fila, 0, n);
            fila[n] = errorMax;
            tabla.add(fila);

            if (errorMax < TOLERANCIA) {
                converge = true;
            } else {
                System.arraycopy(xSiguiente, 0, xAnterior, 0, n);
            }

        } while (!converge && iter < MAX_ITERACIONES);

        if (!converge) {
            throw new IllegalArgumentException("No convergió en " + MAX_ITERACIONES + " iteraciones");
        }

        this.solucionFinal = xSiguiente.clone();
        this.iteracionesUsadas = iter;
        return tabla;
    }

    public boolean estrictaDominante(Matriz m) {
        return estrictaDominante(m.getMatriz());
    }

    public ArrayList<double[]> funcionJacobi(Matriz m) {
        return funcionJacobi(m.getMatriz());
    }

    public double[] getSolucionFinal() { return solucionFinal; }
    public int getIteracionesUsadas()  { return iteracionesUsadas; }
}