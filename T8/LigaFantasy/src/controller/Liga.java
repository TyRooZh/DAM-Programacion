package controller;

import model.Equipo;
import model.Jugador;
import model.Partido;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class Liga {

    private String nombre;
    private ArrayList<Equipo> equipos;
    private ArrayList<Jugador> jugadoresMercado;
    private Equipo campeon;
    private ArrayList<Partido> partidos;

    public Liga() {}

    public Liga(String nombre) {
        this.nombre = nombre;
        this.partidos = new ArrayList<>();
        this.jugadoresMercado = new ArrayList<>();
        this.equipos = new ArrayList<>();
        /*
        * equipos = null
        * jugadores = null
        * partido = null
        * */
    }

    // TODO
    /*
     inscribir equipo

     inscribir jugador
     fichar jugador
     realizar calendario -> de los 20 equipos que tengo que se hagan todos los partidos disponibles
     [A,B,C,D] ->
     a-b
     a-c
     a-d

     b-c
     b-d

     c-d
     recursividad o invertir
     d-c
     d-b
     d-a

     c-
     c-

     b
     */

    public void comenzarCompeticion() {
        for (int i = 0; i < equipos.size()-1; i++) {
            Equipo local = equipos.get(i);
            for (int j = i+1; j < equipos.size(); j++) {
                Equipo visitante = equipos.get(j);
                Partido partido = new Partido(local, visitante);
                partidos.add(partido);
            }
        }

        for (int i = equipos.size()-1; i > 0; i--) {
            Equipo local = equipos.get(i);
            for (int j = i-1; j >= 0 ; j--) {
                Equipo visitante = equipos.get(j);
                Partido partido = new Partido(local, visitante);
                partidos.add(partido);
            }
        }

        Collections.shuffle(partidos);

        for (Partido item: partidos) {
            item.disputar();
        }

        // mostrar clasificacion (ordenar por puntos) y el ganador (el que mas puntos tiene)

        equipos.sort(new Comparator<Equipo>() {
            @Override
            public int compare(Equipo o1, Equipo o2) {
                if(o1.getPuntos() > o2.getPuntos())
                    return 1;
                else if (o1.getPuntos() < o2.getPuntos())
                    return -1;
                return 0;
            }
        });
    }
    

    public void inscribirEquipo(Equipo equipo) {
            // restriccion de nombre
        if(buscarEquipo(equipo.getNombre()) == null) {
            equipos.add(equipo);
            System.out.println("Añadido correctamente");
        } else {
            System.out.println("No se puede añadir");
        }
    }

    public void ficharJugador(String nombre, int id) {
        Equipo equipo = buscarEquipo(nombre);
        Jugador jugador = buscarJugador(id);
        if (equipo!= null && jugador != null) {
            // meter en el equipo y quitar del mercado
           if(equipo.ficharJugador(jugador)) {
               jugadoresMercado.remove(jugador);
           }
        }
        System.out.println("Fallo en el proceso. No se ha podido fichar");
    }

    public void venderJugador(int id, String nombre) {
        Equipo equipo = buscarEquipo(nombre);
        if(equipo!= null) {
            Jugador jugadorVendido = equipo.venderJugador(id);
            if(jugadorVendido != null) {
                jugadoresMercado.add(jugadorVendido);
            }
        }
        System.out.println("Borrado correctamente");
    }

    public void mostrarEquipos() {
        for (Equipo item: equipos) {
            item.mostrarDatos();
        }
    }

    public void registrarJugadorMercado(Jugador jugador) {
        // restriccion por id
        if(buscarJugador(jugador.getId()) == null) {
            jugadoresMercado.add(jugador);
            System.out.println("Jugador agregado al mercado");
        } else {
            System.out.println("Fallo del sistema");
        }

    }

    public void mostrarMercado() {
        System.out.println("Los jugadores que hay en el mercado");
        for (Jugador item: jugadoresMercado){
            item.mostrarDatos();
        }

    }

    public Equipo buscarEquipo(String nombre) {
        for (Equipo item: equipos) {
            if(item.getNombre().equalsIgnoreCase(nombre)) {
                return item;
            }
        }
        return null;
    }

    public Jugador buscarJugador(int id) {
        for (Jugador item: jugadoresMercado) {
            if(item.getId() == (id)) {
                return item;
            }
        }
        return null;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Equipo> getEquipos() {
        return equipos;
    }

    public void setEquipos(ArrayList<Equipo> equipos) {
        this.equipos = equipos;
    }

    public ArrayList<Jugador> getJugadores() {
        return jugadoresMercado;
    }

    public void setJugadores(ArrayList<Jugador> jugadores) {
        this.jugadoresMercado = jugadores;
    }

    public Equipo getCampeon() {
        return campeon;
    }

    public void setCampeon(Equipo campeon) {
        this.campeon = campeon;
    }

    public ArrayList<Partido> getPartidos() {
        return partidos;
    }

    public void setPartidos(ArrayList<Partido> partidos) {
        this.partidos = partidos;
    }
}
