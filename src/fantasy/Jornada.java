package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Jornada {
    List<Equipo> Equipos= new ArrayList<Equipo>();
    List<Partido> Partidos_Jugados;
    List<Jornada> Jornada_Jugadas = new ArrayList<>();
    int Resultado_Local;
    int Resultado_Visitante;

    Jornada(){
        this.Partidos_Jugados = new ArrayList<Partido>();
        
    }

    //Crear Calendario
    // Método para crear el calendario
    public void CrearCalendario(List<Equipo> equipos) {
        int n = equipos.size();
        boolean esImpar = (n % 2 != 0);

        int jornadas = n - 1;
        List<Equipo> equiposRotables = new ArrayList<>(equipos);
        equiposRotables.remove(0); // Primer equipo fijo

        List<String> partidosIda = new ArrayList<>();
        List<String> partidosVuelta = new ArrayList<>();

        for (int i = 0; i < jornadas; i++) {
            System.out.println("Jornada " + (i + 1) + " (Ida):");
            String partido1 = equipos.get(0) + " vs " + equiposRotables.get(0);
            partidosIda.add(partido1);
            partidosVuelta.add(invertirPartido(partido1));
            System.out.println(partido1);

            for (int j = 1; j < n / 2; j++) {
                String partido = equiposRotables.get(j) + " vs " + equiposRotables.get(n - 1 - j);
                partidosIda.add(partido);
                partidosVuelta.add(invertirPartido(partido));
                System.out.println(partido);
            }

            // Rotamos los equipos excepto el primero
            equiposRotables.add(0, equiposRotables.remove(equiposRotables.size() - 1));
            System.out.println();
        }

        // Generamos la vuelta invirtiendo los enfrentamientos
        for (int i = 0; i < jornadas; i++) {
            System.out.println("Jornada " + (jornadas + i + 1) + " (Vuelta):");
            for (String partido : partidosVuelta.subList(i * (n / 2), (i + 1) * (n / 2))) {
                System.out.println(partido);
            }
            System.out.println();
        }
    }

    private static String invertirPartido(String partido) {
        String[] equipos = partido.split(" vs ");
        return equipos[1] + " vs " + equipos[0]; // Invierte local y visitante
    }
    //Simular Jornada

    @Override
    public String toString() {
        return "Jornada [Equipos=" + Equipos + ", Partidos_Jugados=" + Partidos_Jugados + ", Jornada_Jugadas="
                + Jornada_Jugadas + ", Resultado_Local=" + Resultado_Local + ", Resultado_Visitante="
                + Resultado_Visitante + "]";
    }
    
    
}
