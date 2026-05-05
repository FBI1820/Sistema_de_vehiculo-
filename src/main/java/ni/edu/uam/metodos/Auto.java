package ni.edu.uam.metodos;

public class Auto extends Vehiculo{
    private int numeroPuertas;
    private String tipoCombustible;

    public Auto(String marca, String modelo, int año, double velocmax, double kilometraje,
                int numeroPuertas, String tipoCombustible) {
        super(marca, modelo, año, velocmax, kilometraje);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Número de puertas: " + numeroPuertas);
        System.out.println("Tipo de combustible: " + tipoCombustible);
    }

}