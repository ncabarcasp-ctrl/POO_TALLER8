package ejercicio1;

public class Vehiculo {
    protected String marca;
    protected double velocidadMaxima;

    public Vehiculo(String marca, double velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void mostrarInformacion() {
        System.out.println("Vehículo Marca: " + marca + " | Velocidad Máxima: " + velocidadMaxima + " km/h");
    }
}