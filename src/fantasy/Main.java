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
        int i = 0;
        for (Jornada jornada : Main.Jornadas_Creadas) {
            i++;
            System.out.println("Jornada " + i + " Ida");
            
            int m = 1; // Te preguntaras , porque no utilizas simplemente k+1 , porque me gusta mas la m y veo mejor la logica diferenciando el nombre
            for (int k = 0; k < jornada.Equipos.size(); k += 2) {
                if (m < jornada.Equipos.size()) {
                    Equipo equipo1 = jornada.Equipos.get(k);
                    Equipo equipo2 = jornada.Equipos.get(m);
                    System.out.println(equipo1.getNombre()+ " Local " + " vs " + equipo2.getNombre()+ " Visitante ");
                   
                }
                m += 2; 
            }
            System.out.println();
        }
    }
        

}
