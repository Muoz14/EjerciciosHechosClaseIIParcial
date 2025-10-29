package Recursividad;

import Recursividad.clases.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Clase 1 Recursividad
//        System.out.println("RECURSIVIDAD");
//
//        Recursividad r = new Recursividad();
//
//        r.contarAtras(10);

        //Clase 2 For hechizo
//        For f = new For(0, 100, 1);
//
//        f.forPirata();

        //Clase 3 CicloWhile Hechizo
//        CicloMientras cm = new CicloMientras(1, 5);
//
//        cm.CicloWhileDePobres();

        //Clasee 4 Ecuacion
//        Ecuacion ecu = new Ecuacion(1, 1, 1);
//
//        ecu.ecuacionFH();

        //Clase 5 Factorial de un numero
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese un numero: ");
        int numero = entrada.nextInt();

        FactorialN fn = new FactorialN(1, numero, 1);

        System.out.println("El factorial de " + numero + " es = " + fn.factorialN());


    }
}