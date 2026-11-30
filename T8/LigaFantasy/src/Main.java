import model.Equipo;
import model.Jugador;
import model.Partido;
import util.Posicion;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        int id = 0;
        ArrayList<String> lista = new ArrayList<>();

        final String [] posiciones = new String[] {"POR", "DEF", "MED", "DEL"};

        Jugador vinicius = new Jugador(1, "Vinicius", 89, 100000, Posicion.DEL);
        Jugador pedri = new Jugador(2, "Pedri", 95, 200000, Posicion.MED);
        Jugador arbeloa = new Jugador(3, "Alvaro", 50000, Posicion.DEF);
        Jugador lamine = new Jugador(4, "Lamine", 350000, Posicion.DEL);

        Equipo madrid = new Equipo("Real Madrid", 1000000000);
        //arbeloa.mostrarDatos();
        Partido partido = new Partido();

        madrid.getPlantilla().add(vinicius);
        madrid.getPlantilla().add(lamine);
        madrid.ficharJugador(vinicius);
        madrid.ficharJugador(pedri);
        madrid.ficharJugador(lamine);
        madrid.mostrarJugadores();
        madrid.venderJugador(3);

        System.out.println("Lista = "+lista);



    }
}
