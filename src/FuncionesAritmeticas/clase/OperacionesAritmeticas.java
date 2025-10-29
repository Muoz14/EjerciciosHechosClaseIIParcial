package FuncionesAritmeticas.clase;

public class OperacionesAritmeticas {

    int suma;
    int resta;
    int multi;
    double division;
    double potencia;

    public OperacionesAritmeticas(int n1, int n2){

        this.suma = n1 + n2;
        this.resta = n1 - n2;
        this.multi = n1 * n2;
        this.division = n1 / n2;
        this.potencia = Math.pow(n1, n2);

    }

    public void suma(){

        System.out.println("El resultado de la suma = " + suma);

    }

    public void resta(){

        System.out.println("El resultado de la resta = " + resta);

    }

    public void multiplicacion(){

        System.out.println("El resultado de la multiplicacion = " + multi);

    }

    public void division(){

        System.out.println("El resultado de la division = " + division);

    }

    public void potencia(){

        System.out.println("El resultado de la potencia = " + potencia);

    }

    public void mostrarInfo(){

        suma();
        resta();
        multiplicacion();
        division();
        potencia();

    }

}
