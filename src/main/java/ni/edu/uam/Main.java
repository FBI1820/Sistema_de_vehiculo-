package ni.edu.uam;

import ni.edu.uam.metodos.Auto;
import ni.edu.uam.metodos.Camion;
import ni.edu.uam.metodos.Moto;

import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                // Ejemplo: crear un automóvil con datos ingresados por el usuario
                System.out.println("=== Registro de Automóvil ===");
                System.out.print("Marca: ");
                String marca = sc.nextLine();

                System.out.print("Modelo: ");
                String modelo = sc.nextLine();

                System.out.print("Año: ");
                int año = sc.nextInt();

                System.out.print("Velocidad máxima (km/h): ");
                double velocmax = sc.nextDouble();

                System.out.print("Kilometraje (km): ");
                double kilometraje = sc.nextDouble();

                System.out.print("Número de puertas: ");
                int puertas = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                System.out.print("Tipo de combustible: ");
                String combustible = sc.nextLine();

                // Crear objeto Automovil con los datos ingresados
                Auto auto = new Auto(marca, modelo, año, velocmax, kilometraje, puertas, combustible);

                System.out.println("\n--- Información del Automóvil ---");
                auto.encender();
                auto.mostrarInformacion();
                auto.apagar();

                sc.close();
        }
}
