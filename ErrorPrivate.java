//Ejercicio 3: Uso Incorrecto de private
//1. Intenta crear una clase que declare una propiedad private y accede a ella directamente desde otra clase. Observa los errores de compilación.
//2. Crea una clase que no implemente métodos get y set para un atributo private, y discute cómo podría afectar la protección de datos
public class ErrorPrivate {
    private String nombre;
    private String clase;
    private int edad;
    
    /*Para una clase sin getters ni setters, el atributo
     * queda completamente sellado, no se puede modificar ni acceder a
     * el desde ningún lado.
     */
}