package com.mycompany.temperaturas3d;

public class Temperaturas3D {

    public static void main(String[] args) {
        /*
        Tarea: Registro de Temperaturas Diarias
        Iteración de arreglos multidimensionales con bucles anidados.
        */

        // Listas base
        String[] ciudades = {"Puerto Quito", "Guayaquil", "Pedro Vicente"};
        String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        String[] semanas = {"Semana 1", "Semana 2"};

        int numCiudades = ciudades.length;
        int numDias = dias.length;
        int numSemanas = semanas.length;

        // Matriz 3D [ciudad][día][semana]
        double[][][] temperaturas = new double[numCiudades][numDias][numSemanas];

        // Asignar valores fijos (15°C a 30°C aprox.)
        for (int c = 0; c < numCiudades; c++) {
            for (int d = 0; d < numDias; d++) {
                for (int s = 0; s < numSemanas; s++) {
                    temperaturas[c][d][s] = 15 + d + s + c; 
                    // fórmula simple que genera valores distintos sin Random
                }
            }
        }

        // Mostrar datos y calcular promedios por ciudad y semana
        System.out.println("=== Registro de Temperaturas Diarias ===\n");

        for (int c = 0; c < numCiudades; c++) {
            System.out.println("Ciudad: " + ciudades[c]);

            for (int s = 0; s < numSemanas; s++) {
                double suma = 0;
                System.out.println("  " + semanas[s]);

                for (int d = 0; d < numDias; d++) {
                    double temp = temperaturas[c][d][s];
                    System.out.println("    " + dias[d] + ": " + temp + " grados C");
                    suma += temp;
                }

                double promedio = suma / numDias;
                System.out.printf("  Promedio de la %s: %.2f grados C%n%n", semanas[s], promedio);
            }
            System.out.println("------------------------------------");
        }
    }
}
