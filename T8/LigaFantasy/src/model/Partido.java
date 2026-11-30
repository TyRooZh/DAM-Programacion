package model;

public class Partido {
    private Equipo equipoLocal, equipoVisitante;
    private int golesLocal, golesVisitantes;
    private String fecha;

    public Partido() {}
    public Partido(Equipo equipoLocal, Equipo equipoVisitante) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
    }

    public void disputar() {
        // TODO
        // Cada vez que se juega un partido
        // random (0-3) -> a cada equipo
        // eL: 3 eV: 2 eL +3 puntos
        // eL: 2 eV: 3 -> +3 eV
        // eL: 2 eV: 2 -> eV / eL +1 puntos
        // atributos puntos, puntuacion,
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(Equipo equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(Equipo equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitantes() {
        return golesVisitantes;
    }

    public void setGolesVisitantes(int golesVisitantes) {
        this.golesVisitantes = golesVisitantes;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
