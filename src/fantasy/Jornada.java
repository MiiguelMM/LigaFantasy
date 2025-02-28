package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Jornada {
    List<Equipo> Equipos;
    List<Partido> Partidos_Creados;
    List<Jornada> Jornada_Creadas = new ArrayList<>();
    private int jornadaActual = 0; 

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
        if (jornadaActual >= jornadas.size()) {
            System.out.println("Todas las jornadas han sido simuladas.");
            return;
        }
    
        Jornada jornada = jornadas.get(jornadaActual);
        Partido partido = new Partido();
        System.out.println();
    
        System.out.println("===== Simulación de Jornada " + (jornadaActual + 1) + " =====");
    
        for (int i = 0; i < jornada.Equipos.size(); i += 2) {
            Equipo equipoLocal = jornada.Equipos.get(i);
            Equipo equipoVisitante = jornada.Equipos.get(i + 1);
    
            partido.SimularPartido(equipoLocal, equipoVisitante);
        }
    
        jornadaActual++; // Avanzar a la siguiente jornada para la próxima vez que se llame al método
    }
    
    void imprimirCalendario(List<Jornada> Jornadas_Creadas) {
        int i = 0;
        int cambioVuelta = Jornadas_Creadas.size() / 2; // Calculo cuando empieza la vuelta para imprimir bien

        for (Jornada jornada : Jornadas_Creadas) {
            i++;
            if (i <= cambioVuelta) {
                System.out.println("Jornada " + i + " Ida");
            } else {
                System.out.println("Jornada " + i + " Vuelta");
            }

            int m = 1; // Te preguntaras, porque no utilizas simplemente k+1, porque me gusta mas la m y veo mejor la logica diferenciando el nombre
            for (int k = 0; k < jornada.Equipos.size(); k += 2) {
                if (m < jornada.Equipos.size()) {
                    Equipo equipo1 = jornada.Equipos.get(k);
                    Equipo equipo2 = jornada.Equipos.get(m);
                    System.out.println(equipo1.getNombre() + " Local " + " vs " + equipo2.getNombre() + " Visitante ");
                }
                m += 2; 
            }
            System.out.println();
        }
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
