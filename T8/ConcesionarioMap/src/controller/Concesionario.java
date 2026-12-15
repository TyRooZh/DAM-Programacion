package controller;

import model.Coche;

import java.util.HashMap;

public class Concesionario {

    private HashMap<Integer, Coche> coches;
    private double caja;

    public Concesionario() {
        coches = new HashMap<>();
    }

    public void getAllCoches() {
        if (coches.isEmpty()) {
            System.out.println("No hay datos que listar");
        } else {

        }
    }
    public boolean addCoche(Coche coche){
        // el coche que estaba asociado a esa clcve
            // si no tenias un mapeo te devuelve -> null
        if (coches.containsKey(coche.getnBastidor())) {
            System.out.println("No se puede asociar este bastidor");
            return false;
        }
        coches.put(coche.getnBastidor(), coche);
        return true;

    }


    public HashMap<Integer, Coche> getCoches() {
        return coches;
    }

    public void setCoches(HashMap<Integer, Coche> coches) {
        this.coches = coches;
    }

    public double getCaja() {
        return caja;
    }

    public void setCaja(double caja) {
        this.caja = caja;
    }
}
