package ejercicio1;

// Usamos extends para heredar de Vehiculo
public class Coche extends Vehiculo {
    private int numeroDePuertas;

    public Coche(String marca, double velocidadMaxima, int numeroDePuertas) {
        super(marca, velocidadMaxima); // Llama al constructor de la clase padre
        this.numeroDePuertas = numeroDePuertas;
    }

    // Sobrescribimos el método para incluir las puertas
    @Override
public void mostrarInformacion() {
    System.out.println(
        "Marca: " + marca +
        " | Velocidad Máxima: " + velocidadMaxima +
        " km/h | Puertas: " + numeroDePuertas
    );
    
    }
}