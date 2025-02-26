package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static List<Jugador> Jugadores_Liga = new ArrayList<>();
    static List<Equipo> Equipos_Liga = new ArrayList<>();
    static List<Jornada> Jornadas_Creadas = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        try {
            Class.forName("fantasy.LaLigaBDD"); 
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        
    
       
        

        Partido partido1 = new Partido();
        partido1.SimularPartido(Equipos_Liga.get(3), Equipos_Liga.get(0));
        System.out.println(Equipos_Liga.get(3));
        System.out.println(Equipos_Liga.get(0));

        Jornada jornada1 = new Jornada();
        jornada1.CrearCalendario(Equipos_Liga);
        jornada1.Jornada_Vuelta(Jornadas_Creadas);
        jornada1.imprimirCalendario(Jornadas_Creadas);
        jornada1.SimularJornada(Jornadas_Creadas);
        jornada1.SimularJornada(Jornadas_Creadas);
        jornada1.SimularJornada(Jornadas_Creadas);
        jornada1.SimularJornada(Jornadas_Creadas);
        jornada1.SimularJornada(Jornadas_Creadas);
        jornada1.SimularJornada(Jornadas_Creadas);
        jornada1.SimularJornada(Jornadas_Creadas);
        
      

    }
    

}
