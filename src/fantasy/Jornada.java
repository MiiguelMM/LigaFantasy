package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Jornada {
    List<Equipo> Equipos;
    List<Partido> Partidos_Creados;
    List<Jornada> Jornada_Creadas = new ArrayList<>();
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
                jornadasGeneradas++;  // Incrementamos el contador de jornadas generadas
            }
        }
    }
    
    
    
    // Método para comprobar si la jornada ya existe en el calendario
    boolean ComprobarJornada(List<Jornada> Jornadas, Jornada JornadaNueva) {  
        for (Jornada Jornadass : Jornadas) {
            int m = 1; // Iniciamos la variable m
            
            // Recorremos la jornada existente (recuerda que m se incrementa de 2 en 2)
            for (int i = 0; i < Jornadass.Equipos.size(); i += 2) {
                if (m >= Jornadass.Equipos.size()) break; // Evitamos IndexOutOfBoundsException (se añade este control)
    
                Equipo Equipo1 = Jornadass.Equipos.get(i);
                String NombreEquipo1 = Equipo1.getNombre();
                Equipo Equipo2 = Jornadass.Equipos.get(m);
                String NombreEquipo2 = Equipo2.getNombre();
                Equipo EquipoNuevo1 = JornadaNueva.Equipos.get(i);
                String NombreEquipoNuevo1 = EquipoNuevo1.getNombre();
                Equipo EquipoNuevo2 = JornadaNueva.Equipos.get(m);
                String NombreEquipoNuevo2 = EquipoNuevo2.getNombre();
                
                // Comprobamos si el par de equipos de la jornada nueva es igual o invertido
                if ((NombreEquipo1.equals(NombreEquipoNuevo1) && NombreEquipo2.equals(NombreEquipoNuevo2)) ||
                    (NombreEquipo1.equals(NombreEquipoNuevo2) && NombreEquipo2.equals(NombreEquipoNuevo1))) {
                    // Los equipos ya se enfrentaron en jornadas previas, incluyendo los partidos invertidos
                    return true;  // La jornada se repite
                }
    
                m += 2; // Incrementamos m de 2 en 2
            }
        }
        return false; // No hay jornada repetida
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
   
}           

