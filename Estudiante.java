
//Crea una clase Estudiante con las propiedades nombre, edad y notaPromedio. Define:
//1. Todas las propiedades deben ser privadas.
//2. Proporciona métodos get y set para cada propiedad, incluyendo validaciones en los métodos set.
//3. Crea una clase de prueba para crear instancias de Estudiante y acceder a las propiedades.
public class Estudiante {
    //Atributos encapsulados
    private String nombre;
    private int edad;
    private double notaPromedio;
    
    //Constructor inicializado con los metodos setters con validacion
    public Estudiante(String nombre, int edad, double notaPromedio){
        setnombre(nombre);
        setedad(edad);
        setnotaPromedio(notaPromedio);
        mostrarValores();
    }
    
    //Metodos getters y setters
    public String getnombre(){
        return nombre;
    }
    
    public void setnombre(String nombre){
        if (nombre == null){
            System.out.println("Error, este dato esta vacio");
        }else{
            this.nombre= nombre;
        }
        
    }
    
    public int getedad(){
        return edad;
    }
    
    public void setedad(int edad){
        if (edad > 0){
           this.edad= edad; 
        }else{
            System.out.println("Error, la edad debe ser mayor de Cero");
        }
        
    }
    
    public double getnotaPromedio(){
        return notaPromedio;
    }
    
    public void setnotaPromedio(double notaPromedio){
        if (notaPromedio >= 0.0 && notaPromedio <= 5.0){
           this.notaPromedio = notaPromedio; 
        }else{
            System.out.println("Error, la nota promedio no puede ser menor a 0.0 ni mayor a 5.0");
        }
        
    }
    
    //Metodo mostrar valores
    public void mostrarValores(){
        System.out.println("El nombre del estudiante es: " + getnombre() +
        "\nLa edad del estudiante es: " + getedad() +
        "\nEl promedio del estudiante es: " + getnotaPromedio());
    }
    
}