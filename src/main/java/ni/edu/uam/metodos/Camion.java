package ni.edu.uam.metodos;

public class Camion extends Vehiculo {

    private double capacidadCarga;
    private int numeroEjes;

    public Camion(String marca, String modelo, int año, double velocmax, double kilometraje,
                  double capacidadCarga, int numeroEjes) {
        super(marca, modelo, año, velocmax, kilometraje);
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();   
        System.out.println("Capacidad de carga: " + capacidadCarga + " toneladas");
        System.out.println("Número de ejes: " + numeroEjes);
    }
}
