package Raices;

public class Ejemplo3 extends Funcion {

    private String funcion1= "f(x)= 3x-e^x";
    private String derivada = "f'(x)=3-e^x";

    @Override
    public double calcularValorFuncion(double a) {
        return 3* a - Math.exp(a);
    }
    @Override
    public double calcularValorDerivada(double a){
        return 3-Math.exp(a);
    }

    public static String toStringFunc(){
        return "f(x) = 3x - e<sup>x</sup>";
    }
}

