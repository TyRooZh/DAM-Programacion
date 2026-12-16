import model.Persona;

public class Main {
    public static void main(String[] args) {

        // Persona.id = 10;
        Persona.setId(10);
        Persona persona1 = new Persona();
        // persona1.setId(1);
        //Persona.setId(1);
        // nombre = null correo = null telefono = 0

        Persona persona2 = new Persona("Lucia", "lucia@gmail.com", 1234);
        //Persona.setId(2);
        // nombre = Lucia correo = lucia@gmail.com telefono = 1234

        Persona persona3 = new Persona("Juan", "juan@gmail.com");
        //Persona.setId(3);
        // nombre = Juan correo = juan@gmail.com telefono = 0

        Persona persona4 = new Persona("Marta");
        //Persona.setId(4);
        // nombre = Marta correo = null telefono = 0

        persona1.direccion = "MAdrid";
        persona2.direccion = "Barcelona";
        persona3.direccion = "Valencia";
        persona4.direccion = "Sevilla";

        // persona1.estado = "asdasd";


        // persona2.mandarEmail();

    }
}
