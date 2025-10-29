package Recursividad.clases;

public class CicloMientras {

    public int inicio;
    public int fin;
    public boolean condicion;

    public CicloMientras(int i, int f){

        this.inicio = i;
        this.fin = f;

    }

    public void CicloWhileDePobres(){

        if (inicio < fin) {

            System.out.println("Valor actual: " + inicio);

            inicio++;

            CicloWhileDePobres();

        }

    }

}
