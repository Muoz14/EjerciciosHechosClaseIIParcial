package Recursividad.clases;

public class Ecuacion {


    int rangoInicio;
    int rangoFin;
    int incremento;

    double suma = 0;

    // Constructor
    public Ecuacion(int rangoInicio, int rangoFin, int incremento)
    {

        this.rangoInicio = rangoInicio;
        this.rangoFin = rangoFin;
        this.incremento = incremento;

    }

    public void ecuacionFH(){

        double ecuacion = 2 * rangoInicio + 1;

        if(rangoInicio > rangoFin )
        {
            System.out.println(suma);
            return;
        }

        suma += Math.pow(ecuacion, (1 / ecuacion));

        rangoInicio += incremento;
        ecuacionFH();

    }

}
