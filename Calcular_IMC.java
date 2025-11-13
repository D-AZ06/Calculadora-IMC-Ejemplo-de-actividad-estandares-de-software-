/* Calculadora para obtener el indice de masa corporal */

import java.util.Scanner; // importamos paquete para que el programa pueda leer lo ingresado en la consola

public class Calcular_IMC {
    public static void main(String[] args) {
        
        Scanner obtenerValor = new Scanner(System.in); // instancia del paquete para leer lo ingresado en la consola
        double peso, alturaCentimetros, alturaMetros, imc; // declaración de variables

        System.out.print("Ingrese su peso en KG: ");
        peso = obtenerValor.nextDouble();

        System.out.print("Ingrese su altura en 'cm': ");
        alturaCentimetros = obtenerValor.nextDouble();

        alturaMetros = (alturaCentimetros / 100); // convertimos valor de centimetros a metros
        imc = (peso / (alturaMetros * alturaMetros));  
        // imc = Math.round(imc * 100.0) / 100.0; // metodo para que solo se muestren 2 decimales

        System.out.printf("Su indice de masa corporal es: %.2f"+ imc);

        obtenerValor.close();
    }
}