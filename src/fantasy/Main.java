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
        
    
        Jornada jornada1 = new Jornada();
        jornada1.CrearCalendario(Equipos_Liga);
        System.out.println(jornada1);

        Partido partido1 = new Partido();
        partido1.SimularPartido(Equipos_Liga.get(3), Equipos_Liga.get(0));
        System.out.println(Equipos_Liga.get(3));
        System.out.println(Equipos_Liga.get(0));

    }
}
