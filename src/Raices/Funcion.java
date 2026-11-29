package Raices;

public abstract class Funcion{
    //Variables
    protected static final double TOLERANCIA = 0.0001;

    //Funciones:
    public abstract double calcularValorFuncion(double a);
    public abstract double calcularValorDerivada(double a);

}