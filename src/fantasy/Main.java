package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static List<Jugador> Jugadores_Liga = new ArrayList<>();
    static List<Equipo> Equipos_Liga = new ArrayList<>();
    static List<Jornada> Jornadas_Creadas = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        LaLigaBDD  carga = new LaLigaBDD();  
        
      
        Menu menu = new Menu();
        menu.primerMenu();
        
        

    }
    
    

}
