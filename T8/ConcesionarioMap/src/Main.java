import model.Coche;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Coche coche1 = new Coche("Mercedes", "C300", 800000, "Gris", 320, 1234);
        Coche coche2 = new Coche("Audi", "A5", 700000, "Rojo", 220, 2345);
        Coche coche3 = new Coche("Ford", "Focus", 300000, "Azul", 120, 3456);
        Coche coche4 = new Coche("VW", "Tiguan", 500000, "Blanco", 150, 4567);



        HashMap<Integer, Coche> coches= new HashMap<>();

        // añadir
        coches.put(coche1.getnBastidor(),coche1);
        coches.put(coche2.getnBastidor(), coche2);
        coches.put(coche3.getnBastidor(), coche3);
        coches.put(coche4.getnBastidor(), coche4);

        // obtener -> 1

        coches.get(1234);

        // eliminar
        coches.remove (2345);

        if (coches.remove(263794) == null) {
            System.out.println("No se ha borrado");
        } else {
            System.out.println("Borrado correctamente");
        }

        System.out.println("El tamaño de la lista es de "+coches.size());

        // coches.get(1234).mostrarDatos;

        coches.get(4567).mostrarDatos();

        // Obtener todos
        // recorre los valores --> for each

        for ( Coche item : coches.values()) {
            item.mostrarDatos();
        }

        // Recorres las claves

        for (Integer key : coches.keySet()) {
            coches.get(key).mostrarDatos();
        }

        // Recorre el par key-value

        for (Map.Entry<Integer, Coche> item : coches.entrySet()) {
            item.getValue().mostrarDatos();
            //item.getKey();
        }



    }
}
