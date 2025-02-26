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

    public void CrearCalendario(List<Equipo> EquiposLiga) {
        int Jornadas = EquiposLiga.size() - 1;  // El número de jornadas necesarias
        int Partidos = EquiposLiga.size() / 2;  // Número de partidos por jornada

        // Lista para almacenar los partidos ya generados
        List<String> partidosGenerados = new ArrayList<>();

        // Generamos las jornadas
        int jornadasGeneradas = 0;
        while (jornadasGeneradas < Jornadas) { 
            Jornada JornadaNueva = new Jornada();
            List<Equipo> EquiposCopia = new ArrayList<>(EquiposLiga);

            // Creamos los partidos para la jornada
            boolean jornadaRepetida = false;
            for (int k = 0; k < Partidos; k++) {
                int random1 = (int) (Math.random() * EquiposCopia.size());
                Equipo Equipo_Seleccionado1 = EquiposCopia.remove(random1);

                int random2 = (int) (Math.random() * EquiposCopia.size());
                Equipo Equipo_Seleccionado2 = EquiposCopia.remove(random2);

                // Crear una representación del partido en el formato "Equipo1 vs Equipo2"
                String partido = Equipo_Seleccionado1.getNombre() + " vs " + Equipo_Seleccionado2.getNombre();
                String partidoInvertido = Equipo_Seleccionado2.getNombre() + " vs " + Equipo_Seleccionado1.getNombre();

                // Verificamos si el partido ya fue generado (en cualquier orden)
                if (partidosGenerados.contains(partido) || partidosGenerados.contains(partidoInvertido)) {
                    jornadaRepetida = true;
                    break;  // Si encontramos un partido repetido, rompemos el bucle y no añadimos esta jornada
                }

                // Si el partido no está repetido, lo añadimos a la lista de partidos generados
                partidosGenerados.add(partido);

                // Añadir los equipos al conjunto de equipos de la jornada
                JornadaNueva.Equipos.add(Equipo_Seleccionado1);
                JornadaNueva.Equipos.add(Equipo_Seleccionado2);
            }

            // Si la jornada no es repetida, la añadimos a las jornadas creadas
            if (!jornadaRepetida) {
                Main.Jornadas_Creadas.add(JornadaNueva);
                jornadasGeneradas++;  
            }
        }
    }

    // Método para hacer las jornadas vuelta
    void Jornada_Vuelta(List<Jornada> JornadasIDA) {
        // Para cada jornada de ida, crea una jornada de vuelta
        for (Jornada jornada : new ArrayList<>(JornadasIDA)) {
            Jornada vuelta = new Jornada();
            // Recorre los partidos (pares de equipos) de la jornada
            for (int i = 0; i < jornada.Equipos.size(); i += 2) {
                // Aseguramos que existe un equipo en la posición siguiente
                if (i + 1 < jornada.Equipos.size()){
                    // Intercambiamos el orden: el visitante de ida se vuelve local y viceversa
                    Equipo equipoLocal = jornada.Equipos.get(i + 1);
                    Equipo equipoVisitante = jornada.Equipos.get(i);
                    vuelta.Equipos.add(equipoLocal);
                    vuelta.Equipos.add(equipoVisitante);
                }
            }
            // Agregamos la jornada de vuelta a la lista general
            Main.Jornadas_Creadas.add(vuelta);
            System.out.println(vuelta);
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
