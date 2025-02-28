package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static List<Jugador> Jugadores_Liga = new ArrayList<>();
    static List<Equipo> Equipos_Liga = new ArrayList<>();
    static List<Jornada> Jornadas_Creadas = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        LaLigaBDD  carga = new LaLigaBDD();
        
    
        
      

    }
    static void ImprimirClasificacion(List<Equipo> equiposLiga) {
    
        // Elegimos el primer equipo como referencia
        Equipo primero = equiposLiga.get(0);
    
        // Ordenamos la lista 
        for (int i = 0; i < equiposLiga.size() - 1; i++) {
            for (int j = 0; j < equiposLiga.size() - i - 1; j++) {
                if (equiposLiga.get(j).getPuntos_Liga() < equiposLiga.get(j + 1).getPuntos_Liga()) {
                    // Intercambiamos los equipos si el siguiente tiene más puntos
                    Equipo temp = equiposLiga.get(j);
                    equiposLiga.set(j, equiposLiga.get(j + 1));
                    equiposLiga.set(j + 1, temp);
                }
            }
        }
    
        // Mostramos la clasificación
        System.out.println("===== Clasificación =====");
        int posicion = 1;
        for (Equipo equipo : equiposLiga) {
            System.out.println(posicion + ". " + equipo.getNombre() + 
                               " - Puntos: " + equipo.getPuntos_Liga()+
                               " | Goles Marcados: " + equipo.getGoles_Marcados() +
                               " | Goles Recibidos: " + equipo.getGoles_Recibidos() +
                               " | Dinero: $" + equipo.getDinero() +
                               " | Partidos Ganados: " + equipo.getPartidos_Ganados() +
                               " | Partidos Empatados: " + equipo.getPartidos_Empatados() +
                               " | Partidos Perdidos: " + equipo.getPartidos_Perdidos());
            posicion++;
        }
    }
    
    

}
