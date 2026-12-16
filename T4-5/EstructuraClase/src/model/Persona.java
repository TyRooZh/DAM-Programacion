package model;

// el molde del futuro objeto -> espacio memoria

public class Persona {

    // atributos -> cualificaban al objeto: define una caracteristica
        // acceso tipo nombre
        // private -> acceso mediante metodos: ENCAPSULAMIENTO

    private static int id;
    private String nombre;
    private String correo;
    private int telefono;
    public String direccion;
    protected String estado;


    // contructores -> hacer realidad el futuro objeto. Dar valores inicales a los atributos
        // "siempre" tengo un constructor. Si escribo uno diferente al vacio, el vacio quea enmascarado

    // sobrecarga -> tener n metodos con el mismo nombre, pero con diferente firma

    public Persona() {}

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public Persona(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public Persona(String nombre, String correo, int telefono) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        // THIS hace referencia al futuro objeto
    }

    // metodos -> funcionalidades
        // getter y setter


    public void mandarEmail() {
        System.out.println("Mandando mail a "+correo);
    }

    public void mandarEmail(String correo) {
        System.out.println("Mandando un mail a la direccion "+correo);
    }

    public void mostrarDatos() {
        System.out.println("Persona{" +
                "nombre='" + nombre + '\'');
    }

    protected void metodoProtected() {
        System.out.println("Metodo que es protected");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public static int getId() {
        return id;
    }

    public static void setId(int id) {
        Persona.id = id;
    }
}


