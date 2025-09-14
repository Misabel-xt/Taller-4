//Ejercicio 2: Clase Coche
//Crea una clase Coche con las propiedades marca, modelo y velocidadMaxima. Define:
//1. Todas las propiedades deben ser privadas.
//2. Proporciona un método acelerar que incremente velocidadMaxima solo si el incremento es positivo.
//3. Crea una clase de prueba que intente acceder a las propiedades directamente y observa los errores de compilación.
public class Coche {
    //Atributos privados 
    private String marca;
    private String modelo;
    private double velocidadMaxima;
    
    /*Constructor para el ejemplo de errores al intentar acceder
     * a los metodos directamente
     
     public Coche(String modelo, String marca, double velocidadMaxima){
         this.marca = marca;
         this.modelo = modelo;
         this.velocidadMaxima = velocidadMaxima;
     }*/
    
    /*Constructor inicializado con los setters para 
    asi usar la validacion*/
    public Coche(String marca, String modelo, double velocidadMaxima){
        setmarca(marca);
        setmodelo(modelo);
        setvelocidadMaxima(velocidadMaxima);
        mostrarValores();
    }
    
    //Metodo acelerar para cambiar valor de velocidadMaxima
    public void acelerar(double incremento) {
         if (incremento > 0) {
             velocidadMaxima += incremento;
         }else{
             System.out.println("Error, no puedes acelerar con numeros negativos o iguales a 0");
         }
    } 
    
    //Getters y setters para acceder a los valores y mostrarlos también
    public String getmarca(){
        return marca;
    }
    
    public void setmarca(String marca){
        if (marca == null){
            System.out.println("Error, no se ha colocado el valor de marca en esta casilla");
        }else {
            this.marca = marca;
        }
    }
    
    public String getmodelo(){
        return modelo;
    }
    
    public void setmodelo(String modelo){
        if (modelo == null){
            System.out.println("Error, no se ha colocado un valor correspondiente a modelo");
        }else {
            this.modelo = modelo;
        }
    }
    
    public double getvelocidadMaxima(){
        return velocidadMaxima;
    }
    
    public void setvelocidadMaxima(double velocidadMaxima){
        if (velocidadMaxima < 0){
            System.out.println("Error, la velocidad maxima no puede ser menor que 0");
        }else{
            this.velocidadMaxima = velocidadMaxima;
        }
     }
    
    //Metodo para imprimir los valores que se 
    //añadieron a los atributos
    public void mostrarValores(){
        System.out.println("La marca del coches es: " + marca +
        "\nEl modelo del coche es: " + modelo +
        "\nLa velocidad maxima del coche es: " + velocidadMaxima);
    }
    
}