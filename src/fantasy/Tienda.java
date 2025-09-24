package fantasy;

import java.util.List;

public class Tienda {
    Sobre Comun ;
    Sobre Raro ;
    Sobre Epico ;
    Sobre Legendario;

    void ComprarSobreComun(List <Jugador> Jugadores_Liga){
        Equipo TuEquipo = Main.Equipos_Liga.get(19); // TuEquipo Siempre Va a ser el ultimo de la lista
        int Dinero = TuEquipo.getDinero();
        
        if (Dinero>300){
        Sobre Comun = new Sobre("Comun", 300, 5);
        Comun.AbrirSobreComun(Comun, 5);
        TuEquipo.RestarDinero(300); 
        }
        else{
            System.out.println("No tienes el dinero suficiente");
        }


    }
    void ComprarSobreRaro(List<Jugador> Jugadores_Liga) {
        Equipo TuEquipo = Main.Equipos_Liga.get(19); // TuEquipo Siempre Va a ser el último de la lista
        int Dinero = TuEquipo.getDinero();
    
        if (Dinero >= 600) { 
            Sobre Raro = new Sobre("Raro", 600, 5);
            Raro.AbrirSobreRaro(Raro, 5);
            TuEquipo.RestarDinero(600); 
        } else {
            System.out.println("No tienes el dinero suficiente");
        }
    }
    void ComprarSobreEpico(List<Jugador> Jugadores_Liga) {
        Equipo TuEquipo = Main.Equipos_Liga.get(19);
        int Dinero = TuEquipo.getDinero();
    
        if (Dinero >= 1200) { 
            Sobre Epico = new Sobre("Épico", 1200, 5);
            Epico.AbrirSobreEpico(Epico, 5);
            TuEquipo.RestarDinero(1200); 
        } else {
            System.out.println("No tienes el dinero suficiente");
        }
    }
    void ComprarSobreLegendario(List<Jugador> Jugadores_Liga) {
        Equipo TuEquipo = Main.Equipos_Liga.get(19);
        int Dinero = TuEquipo.getDinero();
    
        if (Dinero >= 2500) { 
            Sobre Legendario = new Sobre("Legendario", 2500, 5);
            Legendario.AbrirSobreLegendario(Legendario, 5);
            TuEquipo.RestarDinero(2500); 
        } else {
            System.out.println("No tienes el dinero suficiente");
        }
    }
    
        
    
}

