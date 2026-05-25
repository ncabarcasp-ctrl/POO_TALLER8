package ejercicio4;

// --- ERROR 1: HERENCIA MÚLTIPLE ---
class ClaseA {}
class ClaseB {}

// Descomenta la siguiente línea para ver el error:
// class ClaseC extends ClaseA, ClaseB {} 
/*
 * EXPLICACIÓN ERROR 1:
 * Java no permite que una clase herede de más de una clase padre al mismo tiempo.
 * Esto se hace para evitar la "ambigüedad del diamante" (si ambas clases padre tuvieran
 * un método con el mismo nombre, el hijo no sabría cuál heredar). Una clase en Java solo puede heredar de una única clase base.
 */

// --- ERROR 2: ACCESO A ATRIBUTOS PRIVADOS ---
class ClasePadre {
    private String secreto = "Contraseña123";
}

class ClaseHija extends ClasePadre {
    public void intentarAcceder() {
        // Descomenta la siguiente línea para ver el error:
        // System.out.println(secreto); 
        
        /*
         * EXPLICACIÓN ERROR 2:
         * Aunque 'ClaseHija' hereda de 'ClasePadre', los atributos marcados como 'private'
         * NO son accesibles directamente desde la clase derivada. Solo los elementos
         * 'public' o 'protected' se comparten con los hijos.
         */
    }
}