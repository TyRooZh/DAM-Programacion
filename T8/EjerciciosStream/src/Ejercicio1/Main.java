package Ejercicio1;

public class Main {
    // Primer ejercicio
    // numeros.stream.filter(item->item%2==0).foreach(System.ou.::println);

    // Segundo ejericio
    //nombres.stream.filter(item -> item.length > 4)
    //            .map(String::toUpperCase)
    //            .sort()
    //            .foreach(Sytem.out::println)

    // Tercer Ejercicio
    /*
    productos.stream.filter(item -> item.getPrecio < 100 && item.isDisponible)
                .sort(Comparator.doubleCompare(Producto::getPrecio))
                .foreach(Sytem.out::println)
     */

    // Ejercicio 4
    /*
    estudiantes.stream.filter(item -> item.getNota>= 5).count


     estudiantes.stream.mapToDouble(Estudiante::getNota).average.toDouble
     estudiantes.stream.max(Comparator.compareDouble(Estudiante:.getNota))


    */

    //Ejercicio 5
    /*
    trabajadores.stream.filter(item -> item.getDepartamento.equalIgnoreCase("Ventas")).foreach(System.out::print)
    trabajadores.stream.filter(item -> item.getDepartamento.equalIgnoreCase("Ventas"))
                .mapToDouble(Trabjador::getSalario)
                .average
                .toDouble

     trabajadores.stream.filter(item -> item.getDepartamento.equalIgnoreCase("Desarrolo")).foreach(System.out::print)
     trabajadores.stream.filter(item -> item.getDepartamento.equalIgnoreCase("Desarrolo")).foreach(System.out::print)
                            .mapToDouble(Desarrollo::getSalario)
                            .average
                            .toDouble
     trabajadores.stream.filter(item -> item.getDepartamento.equalIgnoreCase("Diseño")).foreach(System.out::print)

    * */


}

