package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Jornada {
    List<Equipo> Equipos;
    List<Partido> Partidos_Creados;
    List<Jornada> Jornada_Creadas = new ArrayList<>();
    private static int jornadaActual = 0; 

    int Resultado_Local;
    int Resultado_Visitante;

    Jornada(){
        this.Partidos_Creados = new ArrayList<Partido>();
        this.Equipos = new ArrayList<Equipo>();
    }

    public void crearCalendarioRoundRobinDoble(List<Equipo> equipos) {
        int n = equipos.size();
        
        
        
        int numRondas = n - 1;
        int partidosPorJornada = n / 2;
        
        // Lista para almacenar las jornadas de ida
        List<Jornada> jornadasIda = new ArrayList<>();
        // Copia de equipos para manejar la rotación
        List<Equipo> equiposFijos = new ArrayList<>(equipos);
        
        // Generación de las jornadas de ida
        for (int ronda = 0; ronda < numRondas; ronda++) {
            Jornada jornada = new Jornada();
            for (int i = 0; i < partidosPorJornada; i++) {
                Equipo local = equiposFijos.get(i);
                Equipo visitante = equiposFijos.get(n - 1 - i);
                
                // Se evitan partidos con el equipo "Descanso"
                if (!local.getNombre().equals("Descanso") && !visitante.getNombre().equals("Descanso")) {
                    // Se asume que en la jornada, la lista "Equipos" almacena los equipos en pares consecutivos
                    jornada.Equipos.add(local);
                    jornada.Equipos.add(visitante);
                }
            }
            jornadasIda.add(jornada);
            
            // Rotación de equipos: el primer equipo permanece fijo y se rota el resto
            List<Equipo> nuevosEquipos = new ArrayList<>();
            nuevosEquipos.add(equiposFijos.get(0));
            nuevosEquipos.add(equiposFijos.get(n - 1));
            for (int i = 1; i < n - 1; i++) {
                nuevosEquipos.add(equiposFijos.get(i));
            }
            equiposFijos = nuevosEquipos;
        }
        
        // Generación de las jornadas de vuelta invirtiendo local y visitante de cada partido de ida
        List<Jornada> jornadasVuelta = new ArrayList<>();
        for (Jornada jornadaIda : jornadasIda) {
            Jornada jornadaVuelta = new Jornada();
            
            for (int i = 0; i < jornadaIda.Equipos.size(); i += 2) {
                Equipo local = jornadaIda.Equipos.get(i);
                Equipo visitante = jornadaIda.Equipos.get(i + 1);
                // Invertir el orden para la vuelta
                jornadaVuelta.Equipos.add(visitante);
                jornadaVuelta.Equipos.add(local);
            }
            jornadasVuelta.add(jornadaVuelta);
        }
        
        // Se añade tanto la ida como la vuelta a la lista principal de jornadas utilizando add individualmente
        for (Jornada jornada : jornadasIda) {
            Main.Jornadas_Creadas.add(jornada);
        }
        for (Jornada jornada : jornadasVuelta) {
            Main.Jornadas_Creadas.add(jornada);
        }
    }
    

    void SimularJornada(List<Jornada> jornadas) {
        // Definición de códigos ANSI para colores (asegúrate de usar una terminal compatible con ANSI)
        final String RESET = "\u001B[0m";
        final String CYAN = "\u001B[36m";
        final String WHITE = "\u001B[37m";
        final String RED = "\u001B[31m";
    
        if (jornadaActual >= jornadas.size()) {
            System.out.println(RED + " Todas las jornadas han sido simuladas. " + RESET);
            return;
        }
    
        Jornada jornada = jornadas.get(jornadaActual);
        Partido partido = new Partido();
        System.out.println();
    
        // Encabezado mejorado
        System.out.println(CYAN + "╔════════════════════════════════════════════════╗" + RESET);
        System.out.printf(CYAN + "║" + WHITE + "        SIMULACIÓN DE JORNADA %-2d           " + CYAN + "     ║%n", jornadaActual + 1);
        System.out.println(CYAN + "╠════════════════════════════════════════════════╣" + RESET);

    
        for (int i = 0; i < jornada.Equipos.size(); i += 2) {
            Equipo equipoLocal = jornada.Equipos.get(i);
            Equipo equipoVisitante = jornada.Equipos.get(i + 1);
    
            // Simulación del partido (los goles se calculan dentro de SimularPartido)
            partido.SimularPartido(equipoLocal, equipoVisitante);
    
        }
    
        System.out.println(CYAN + "╚════════════════════════════════════════════════╝" + RESET);
        
        jornadaActual++; // Avanzar a la siguiente jornada
    }
    
    
    void imprimirCalendario(List<Jornada> Jornadas_Creadas) {
        
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String BRIGHT_WHITE = "\u001B[97m";
        final String YELLOW = "\u001B[33m";
        final String GREEN = "\u001B[32m";
        final String RED = "\u001B[31m"; 
    
        int i = 0;
        int cambioVuelta = Jornadas_Creadas.size() / 2; 
    
        for (Jornada jornada : Jornadas_Creadas) {
            i++;
            
            String tipoJornada = (i <= cambioVuelta) ? GREEN + "Ida" + RESET : RED + "Vuelta" + RESET;
            System.out.println(BLUE + "══════════════════════════════════════════" + RESET);
            System.out.println(BRIGHT_WHITE + "              Jornada " + i + " - " + tipoJornada + RESET);
            System.out.println(BLUE + "══════════════════════════════════════════" + RESET);
    
            int m = 1; 
            for (int k = 0; k < jornada.Equipos.size(); k += 2) {
                if (m < jornada.Equipos.size()) {
                    Equipo equipo1 = jornada.Equipos.get(k);
                    Equipo equipo2 = jornada.Equipos.get(m);
                    System.out.printf(YELLOW + " %-20s (Local)  vs  %-20s (Visitante) %n" + RESET, 
                                      equipo1.getNombre(), equipo2.getNombre());
                    System.out.println(BLUE + "------------------------------------------" + RESET);
                }
                m += 2;
            }
            System.out.println();
        }
    }
    
    void ImprimirClasificacion(List<Equipo> equiposLiga) {
        // Definición de códigos ANSI para colores (usa una terminal compatible con ANSI)
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String BRIGHT_WHITE = "\u001B[97m";
        final String YELLOW = "\u001B[33m";
        final String GREEN = "\u001B[32m";
        
        // Hacer una copia de la lista de equipos para no modificar la lista original
        List<Equipo> equiposCopia = new ArrayList<>(equiposLiga);
    
        // Ordenamos la copia de la lista por puntos (de mayor a menor)
        for (int i = 0; i < equiposCopia.size() - 1; i++) {
            for (int j = 0; j < equiposCopia.size() - i - 1; j++) {
                if (equiposCopia.get(j).getPuntos_Liga() < equiposCopia.get(j + 1).getPuntos_Liga()) {
                    Equipo temp = equiposCopia.get(j);
                    equiposCopia.set(j, equiposCopia.get(j + 1));
                    equiposCopia.set(j + 1, temp);
                }
            }
        }
    
        // Encabezado de la tabla con colores
        System.out.println(BLUE + "=============================================" + RESET);
        System.out.println(BRIGHT_WHITE + "             CLASIFICACIÓN LIGA              " + RESET);
        System.out.println(BLUE + "=============================================" + RESET);
        System.out.printf(YELLOW + "%-4s %-20s %-4s %-3s %-3s %-8s %-3s %-3s%n" + RESET, 
                          "Pos", "Equipo", "Pts", "GM", "GR", "Dinero", "PG", "PE");
        System.out.println(BLUE + "=============================================" + RESET);
    
        // Imprimir cada equipo con formato y color en los datos
        int posicion = 1;
        for (Equipo equipo : equiposCopia) {
            System.out.printf(GREEN + "%-4d %-20s %-4d %-3d %-3d $%-7d %-3d %-3d%n" + RESET,
                              posicion,
                              equipo.getNombre(),
                              equipo.getPuntos_Liga(),
                              equipo.getGoles_Marcados(),
                              equipo.getGoles_Recibidos(),
                              equipo.getDinero(),
                              equipo.getPartidos_Ganados(),
                              equipo.getPartidos_Empatados());
            posicion++;
        }
    
        System.out.println(BLUE + "=============================================" + RESET);
    }
    
    
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Jornada{");
        sb.append("Equipos=").append(Equipos);
        sb.append(", Partidos_Creados=").append(Partidos_Creados);
        sb.append(", Jornada_Creadas=").append(Jornada_Creadas);
        sb.append(", Resultado_Local=").append(Resultado_Local);
        sb.append(", Resultado_Visitante=").append(Resultado_Visitante);
        sb.append('}');
        return sb.toString();
    }
    public int getJornadaActual() {
        return jornadaActual;
    }

    public void setJornadaActual(int jornadaActual) {
        this.jornadaActual = jornadaActual;
    }
}
