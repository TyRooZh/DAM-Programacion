import java.util.ArrayList;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        // String[] nombres = new String[5];
        ArrayList<String> listaNombre = new ArrayList<>(); //[]


        // añadir elementos -> add
        listaNombre.add("Borja");
        listaNombre.add("Benito");
        listaNombre.add("Maria");
        listaNombre.add("Juan");
        listaNombre.add("Marta");
        listaNombre.add("Luis");

        // Obtener eleemntos -> get
        //System.out.println("Primero "+listaNombre.getFirst());
        //System.out.println("Segundo "+listaNombre.getLast());
        // String nombre = listaNombre.get(1);
        // nombre = "Jose"; --> sigue siendo Benito

        // Cambiar un valor por otro -> set
        // listaNombre.set(1, "Jose");
        // System.out.println("En la posicion 1 es: "+listaNombre.get(1));

        // mostrar lista

        /*for (String item : listaNombre) {
            System.out.println(item);
        }

         */

        /* for (int i = 0; i < listaNombre.size(); i++) {
            System.out.println(listaNombre.get(i));
        }

         */


        //Borrar elemento -> remove removeIf

        // System.out.println("Eliminado el elemento, ya no cuentes con "+listaNombre.remove(2));
        //[Borja, Benito, Juan, Marta, Luis]
        //System.out.println("Eliminado el elemento, eliminado: "+listaNombre.remove("Luis")); -> true

        // Quiero eleminar todos los nombres que empiece por B
        // Recorre -> if -> borra

        /* NO MODIFICO EL TAMAÑO DE LA LISTA CON UN FOREACH
        for (String item : listaNombre) {
            if(item.charAt(0) == 'B')
                listaNombre.remove(item);
        }


        for (int i = 0; i < listaNombre.size(); i++) {
            if(listaNombre.get(i).charAt(0) == 'B')
                listaNombre.remove(i);
            break;
        }
          */

        //[Borja, Benito, Juan, Marta, Luis]
        listaNombre.removeIf(new Predicate<String>() {
            @Override
            public boolean test(String item) {
                // true -> el elemento se borra
                // false -> el elemento no se borra
                // return item.charAt(0) == 'B' && item.charAt(item.length()-1 == 'a');
                return item.length() != 4;

            }
        });

        for (int i = 0; i < listaNombre.size(); i++) {
            if(listaNombre.get(i).equals("Benito")) {
                listaNombre.set(i, "Jose");
            }
        }

        listaNombre.clear();
        if (listaNombre.isEmpty()) {
            System.out.println("No hay lista");
        } else {
            System.out.println(listaNombre);
        }




         System.out.println("EL tamaño de la lista es de "+ listaNombre.size());





    }
}
