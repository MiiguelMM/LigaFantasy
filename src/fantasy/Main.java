package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static List<Jugador> Jugadores_Liga = new ArrayList<>();
    static List<Equipo> Equipos_Liga = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        try {
            Class.forName("fantasy.LaLigaBDD"); // Fuerza la carga de la clase
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        System.out.println(Equipos_Liga);
        System.out.println(Jugadores_Liga);
    }
}
