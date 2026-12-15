import controller.Concesionario;
import model.Coche;

import java.util.Scanner;

public class MainConcesionario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Concesionario concesionario = new Concesionario();
        String marca, modelo, color;
        int cv, precio, bastidor;
        int opcion = 0;
        do {
            System.out.println("1. Agregar coche");
            System.out.println("2. Listar coches");
            System.out.println("Que quieres hacer");
            opcion = scanner.nextInt();
            switch(opcion) {
                case 1 -> {
                    System.out.println("Indica la marca");
                    marca = scanner.next();
                    System.out.println("Indica el model");
                    modelo = scanner.next();
                    System.out.println("indica el color");
                    color = scanner.next();
                    System.out.println("Indica CV");
                    cv = scanner.nextInt();
                    System.out.println("Indica precio");
                    precio = scanner.nextInt();
                    System.out.println("Indica el numero de bastidor");
                    bastidor = scanner.nextInt();
                    boolean resultado = concesionario.addCoche(new Coche(marca,modelo,precio,color,cv,bastidor));
                    System.out.println(resultado ? "Agregado correctamente" : "Fallo en el proceso");
                    /*if (agregadoResultante != null) {
                        System.out.println("Coche agregado correctamente, has modificado a: ");
                        agregadoResultante.mostrarDatos;
                    } else {
                        System.out.println("Agregado correctamente");
                    }

                     */
                }
            }
        } while (opcion != 5);
    }
}
