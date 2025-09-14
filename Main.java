
public class Main {
    
    public static void main(String[] args) {
        //--EJERCICIO 1--
        /*Estudiante E1 = new Estudiante("Chise",16,4.3);
        Estudiante E2 = new Estudiante("",0,-7.3);*/
        
        //--EJERCICIO 2--
        /*Coche C1 = new Coche("Audi","EJSK",60.3);
        C1.acelerar(70);
        System.out.println("El nuevo valor de velocidad maxima es: " + C1.getvelocidadMaxima()) ;
        */
        
        //Clase intentando acceder directamente a los atributos privados 
        /*Coche C2 = new Coche("Vegeta", "777",56.7);
        System.out.println(C2.marca);
        System.out.println(C2.modelo);
        System.out.println(C2.velocidadMaxima);*/
        
        //--EJERCICIO 3--
        /*Primer punto: No le puedes dar valores a atributos
         *privados directamente desde otra clase
         */
        ErrorPrivate E1 = new ErrorPrivate();
        E1.nombre = "Alan";
        E1.clase = "A102";
        E1.edad = 7;
    }
    
}