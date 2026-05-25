package ejercicio3;

public class PruebaEmpleado {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Fabio", 2500);
        Gerente ger = new Gerente("Paula", 5000, "Finanzas");

        System.out.println("--- Detalles del Empleado ---");
        emp.mostrarDetalles();
        System.out.println("\n--- Detalles del Gerente ---");
        ger.mostrarDetalles();
    }
}