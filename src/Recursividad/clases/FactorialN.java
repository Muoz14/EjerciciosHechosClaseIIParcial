package Recursividad.clases;

public class FactorialN {

    int inicio;
    int fin;
    int incremento;

    public FactorialN(int inicio, int fin, int incremento) {

        this.inicio = inicio;
        this.fin = fin;
        this.incremento = incremento;

    }

    public int factorialN(){

        if(inicio > fin){

            return 1;

        }

        int actual = inicio;

        inicio += incremento;

        return actual * factorialN();

    }


}
