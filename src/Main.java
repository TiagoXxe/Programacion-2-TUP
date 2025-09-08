public class Main {
    public static void main(String args[]) {
//        String nombre;
//        int edad;
       // Scanner input = new Scanner(System.in);
        //System.out.println("Ingrese nombre: ");
        //nombre = input.nextLine();
        //System.out.println("Ingrese edad ");
        //edad = input.nextInt();
        //System.out.println("Hola "+ nombre + " su edad es " + edad);

        Persona p1 = new Persona("Tiago", 26,7.5); //Persona() es el metodo constructor, permite crear de manera efectiva una instancia
        Persona p2= new Persona("Juan", 19,9.5);
        Persona p3 = new Persona("Pedro", 23, 7.5);
        Persona p4 = new Persona("Sofia", 25, 8);
        Persona p5 = new Persona("Milagros", 29, 6.7);

        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
        System.out.println(p4.toString());
        System.out.println(p5.toString());


//        System.out.println(p1.comer());
//        System.out.println(p2.comer());
    }
}