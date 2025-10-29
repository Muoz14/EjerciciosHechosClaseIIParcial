package BobConstructor.Clase;

public class Persona {

    // Propiedaews

    String nombre;
    int edad;

    String comida;

    // bobConstructor : inicializa los atributos al crear un objeto
    //Un constructor es un metodo especial dentro de una clase que sirve para crear e inicializar objetos.
    // El nombre del constructor debe ser igual al nombre de la clase

    public Persona(String n, int e, String c){

        this.nombre = n;
        this.edad = e;
        this.comida = c;

    }

    //Metodo para mostrar info
    public void mostrarInfo(){

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");

        alimentacion();

    }

    //Metodo para mostrar la informacion
    public void alimentacion(){

        System.out.println("Le gusta comer " + comida + ".");

    }

}
