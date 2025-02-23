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
        // Número de jornadas necesarias es igual al número de equipos menos 1
        int Jornadas = EquiposLiga.size() - 1;  // El número correcto de jornadas (si tienes 4 equipos, necesitas 3 jornadas)
        int Partidos = EquiposLiga.size() / 2;  // Número de partidos por jornada
        boolean JornadaRepetida = false;
        
        // Limitamos el número máximo de jornadas a generar
        int jornadasGeneradas = 0;
    
        // Generamos solo el número de jornadas necesarias
        while (jornadasGeneradas < Jornadas) { 
            JornadaRepetida = false;  // Reiniciar la bandera para cada nueva jornada
            Jornada JornadaNueva = new Jornada();
            List<Equipo> EquiposCopia = new ArrayList<>(EquiposLiga);
    
            // Creamos los partidos de la jornada
            for (int k = 0; k < Partidos; k++) {
                int random1 = (int) (Math.random() * EquiposCopia.size());
                Equipo Equipo_Seleccionado1 = EquiposCopia.remove(random1);
    
                int random2 = (int) (Math.random() * EquiposCopia.size());
                Equipo Equipo_Seleccionado2 = EquiposCopia.remove(random2);
    
                // Añadimos los partidos a la jornada
                JornadaNueva.Equipos.add(Equipo_Seleccionado1);
                JornadaNueva.Equipos.add(Equipo_Seleccionado2);
            }
    
            // Comprobamos si la jornada ya existe
            JornadaRepetida = ComprobarJornada(Main.Jornadas_Creadas, JornadaNueva);
    
            // Si no se repite, agregamos la jornada
            if (!JornadaRepetida) {
                Main.Jornadas_Creadas.add(JornadaNueva);
                jornadasGeneradas++;  // Aumentamos el contador de jornadas generadas
                
            }
        }
    }
    
    
    
    // Método para comprobar si la jornada ya existe en el calendario
    boolean ComprobarJornada(List<Jornada> Jornadas, Jornada JornadaNueva) {  
        for (Jornada Jornada : Jornadas) {
            int m = 1; // Iniciamos la variable m
            
            // Recorremos la jornada existente (recuerda que m se incrementa de 2 en 2)
            for (int i = 0; i < Jornada.Equipos.size(); i += 2) {
                if (m >= Jornada.Equipos.size()) break; // Evitamos IndexOutOfBoundsException (se añade este control)
    
                Equipo Equipo1 = Jornada.Equipos.get(i);
                Equipo Equipo2 = Jornada.Equipos.get(m);
    
                // Comparamos si los equipos son iguales (mismo partido)
                if (Equipo1.getNombre().equals(Equipo2.getNombre()) || Equipo2.getNombre().equals(Equipo1.getNombre())) {
                    return true; // La jornada se repite (esto es lo que estaba en tu código original)
                }
    
                m += 2;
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

