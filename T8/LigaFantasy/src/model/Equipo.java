package model;

import java.util.ArrayList;
import java.util.function.Predicate;

public class Equipo {

    private int id;
    private String nombre;
    private int presupuesto;
    private ArrayList<Jugador> plantilla;
    private int calidad;
    private int puntos;

    public Equipo() {}

    public Equipo(String nombre, int presupuesto) {
        this.nombre = nombre;
        this.presupuesto = presupuesto > 100000000 ? 1000000 : presupuesto;
        // this.puntos = 0
        // this.calidad = 0
        this.plantilla = new ArrayList<>(); // size 0
    }

    public Equipo(String nombre, int presupuesto, ArrayList<Jugador> plantilla) {
        this.nombre = nombre;
        this.presupuesto = presupuesto > 2000000 ? 1000000 : presupuesto;
        // this.puntos = 0
        // this.calidad = 0
        this.plantilla = plantilla; // size ?
        this.calidad = 0;
        for ( Jugador item : plantilla) {
            calidad+= item.getCalidad();
        }
        calidad /= plantilla.size();
    }

    public void mostrarDatos() {
        System.out.println("nombre = " + nombre);
        System.out.println("presupuesto = " + presupuesto);
        System.out.println("puntos = " + puntos);
    }

    // TODO -> completar los metodos del equipo

    // fichar

    public boolean ficharJugador(Jugador jugador) {
        if(presupuesto>jugador.getPrecio() && plantilla.size()<3) {
            this.presupuesto -= jugador.getPrecio();
            this.plantilla.add(jugador);
            System.out.println("Fichado!");
            return true;
        } else {
            System.out.println("No tienes dinero");
            return false;
        }
    }
    // vender

    public Jugador venderJugador(int id) {

        /*for (Jugador item: plantilla) {
            if (item.getId() == id) {
                presupuesto += item.getPrecio();
                plantilla.remove(item);
                System.out.println("Jugador vendido por "+item.getPrecio());
                return; // termina el metodo --> break, rompe la iteracion del bloque mas cercano, entonces se veria el sout de abajo.
            }
        }
        System.out.println("El jugador no esta en la plantilla");

         */

        Jugador jugador = buscarJugador(id);

        boolean borrado =plantilla.removeIf(new Predicate<Jugador>() {
            @Override
            public boolean test(Jugador jugador) {
                return jugador.getId() == id;
            }
        });

        System.out.println( borrado ? "Borrado correctamente" : "No se encuentra");
        return jugador;
        /*
        if(borrado) {
            System.out.println("Borrado correctamente");
        } else {
            System.out.println("No esta en la plantilla");
        }

         */



    }
    // mostrarJugadoresEstrella

    public void mostrarJugadoresEstrella() {
        for (Jugador item: plantilla) {
            if (item.isEstrella()) {
                item.mostrarDatos();
            }
        }
    }

    public Jugador buscarJugador(int id) {
        for (Jugador item: plantilla) {
            if(item.getId() == id)
                return item;
        }

        return null;

    }

    public void mostrarJugadores() {
        for (Jugador item : plantilla) {
            System.out.println("Mostrando datos de "+getNombre());
            item.mostrarDatos();
        }
    }
    // mostrarEstrellas

    // TODO -> completar el modelo de la liga



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(int presupuesto) {
        this.presupuesto = presupuesto;
    }

    public ArrayList<Jugador> getPlantilla() {
        return plantilla;
    }

    public void setPlantilla(ArrayList<Jugador> plantilla) {
        this.plantilla = plantilla;
    }

    public int getCalidad() {
        return calidad;
    }

    public void setCalidad(int calidad) {
        this.calidad = calidad;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}
