package ni.edu.uam.metodos;

public class Vehiculo {
    private String marca;
    private String modelo;
    private int año;
    private double velocmax;
    private double kilometraje;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, int año, double velocmax, double kilometraje) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.velocmax = velocmax;
        this.kilometraje = kilometraje;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public double getVelocmax() {
        return velocmax;
    }

    public void setVelocmax(double velocmax) {
        this.velocmax = velocmax;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    public void encender() {
        System.out.println("El vehículo está encendido.");
    }

    public void apagar() {
        System.out.println("El vehículo está apagado.");
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + año);
        System.out.println("Velocidad máxima: " + velocmax + " km/h");
        System.out.println("Kilometraje: " + kilometraje + " km");
    }
}



