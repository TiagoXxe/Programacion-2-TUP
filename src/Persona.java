public class Persona {
    //Atributos
    private String nombre;
    private int edad;
    private double promedio;

    //Constructor
    public Persona(String unNombre, int unaEdad, double unPromedio){
        this.nombre = unNombre;
        this.edad  = unaEdad;
        this.promedio = unPromedio;
    }
    //Metodo
    public String toString(){
        return "++++++++++++++++++\nNombre: " + nombre + "\n Edad: " + edad + "\n Promedio: " + promedio; //Listar nombres
    }

    public agregarPersona(){
        System.out.println("Ingrese nombre: ");
    }

}
