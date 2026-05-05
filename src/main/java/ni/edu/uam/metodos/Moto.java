package ni.edu.uam.metodos;

public class Moto extends Vehiculo {
    private int cilindrada;
    private String tipo;

    public Moto(String marca, String modelo, int año, double velocmax, double kilometraje,
                       int cilindrada, String tipo) {
        super(marca, modelo, año, velocmax, kilometraje);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Cilindrada: " + cilindrada + " cc");
        System.out.println("Tipo: " + tipo);
    }
}