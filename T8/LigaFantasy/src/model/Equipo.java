package model;

import java.util.ArrayList;

public class Equipo {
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
    }

    // TODO -> completar los metodos del equipo
    // fichar
    // vender
    // mostrarJugadores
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
