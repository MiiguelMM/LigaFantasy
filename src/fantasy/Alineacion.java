package fantasy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Alineacion {
    List<Jugador> Jugadores_Equipo = new ArrayList<>();
    List<Jugador> DC =new ArrayList<>();
    List<Jugador> EI =new ArrayList<>();
    List<Jugador> ED =new ArrayList<>();
    List<Jugador> MCO =new ArrayList<>();
    List<Jugador> MCI =new ArrayList<>();
    List<Jugador> MCD =new ArrayList<>();
    List<Jugador> Li =new ArrayList<>();
    List<Jugador> LD =new ArrayList<>();
    List<Jugador> DFC_1 =new ArrayList<>();
    List<Jugador> DFC_2 =new ArrayList<>();
    List<Jugador> Por =new ArrayList<>();
    
    Alineacion(){}
    void eleccion(List<Jugador> Jugadores, String posicion) {
        Scanner n = new Scanner(System.in);
        Equipo e = new Equipo();
        e.VerJugadores(Jugadores);  // Mostrar jugadores disponibles en esa posición
        
        System.out.println("Elige el número del jugador por el que quieres cambiar al anterior");
        int opcion = n.nextInt();
    
        
        if (opcion < 1 || opcion > Jugadores.size()) {
            System.out.println("Opción inválida. Por favor, elige un número entre 1 y " + Jugadores.size());
        } else {
            Jugador elegido = Jugadores.get(opcion - 1);
            Equipo TuEquipo = Main.Equipos_Liga.get(19);  // Asume que TuEquipo es el último de la lista
            
            switch (posicion) {
                case "Delantero Centro":
                    TuEquipo.alineacion_elegida.AñadirJugador_DC(elegido);
                    break;
                case "Extremo Izquierdo":
                    TuEquipo.alineacion_elegida.AñadirJugador_EI(elegido);
                    break;
                case "Extremo Derecho":
                    TuEquipo.alineacion_elegida.AñadirJugador_ED(elegido);
                    break;
                case "Medio Centro Ofensivo":
                    TuEquipo.alineacion_elegida.AñadirJugador_MCO(elegido);
                    break;
                case "Medio Centro Izquierdo":
                    TuEquipo.alineacion_elegida.AñadirJugador_MCI(elegido);
                    break;
                case "Medio Centro Defensivo":
                    TuEquipo.alineacion_elegida.AñadirJugador_MCD(elegido);
                    break;
                case "Lateral Izquierdo":
                    TuEquipo.alineacion_elegida.AñadirJugador_Li(elegido);
                    break;
                case "Lateral Derecho":
                    TuEquipo.alineacion_elegida.AñadirJugador_LD(elegido);
                    break;
                case "Defensa Central 1":
                    TuEquipo.alineacion_elegida.AñadirJugador_DFC_1(elegido);
                    break;
                case "Defensa Central 2":
                    TuEquipo.alineacion_elegida.AñadirJugador_DFC_2(elegido);
                    break;
                case "Portero":
                    TuEquipo.alineacion_elegida.AñadirJugador_Por(elegido);
                    break;
                default:
                    System.out.println("Error: Posición incorrecta");
                    break;
            }
        }
    }
    
    //Delantero
    void AñadirJugador(String posicion) {
        
         List <Jugador> Jugadores_Temporales = new ArrayList<>();
         Equipo TuEquipo = Main.Equipos_Liga.get(19);
         List <Jugador> Jugadores_Temporales2 = new ArrayList<>(TuEquipo.Jugadores);
         for (Jugador jugadores : Jugadores_Temporales2){
            if(jugadores.getPosicion().equals(posicion)){
                Jugadores_Temporales.add(jugadores);
            }

        }
        if (Jugadores_Temporales.isEmpty()) {
            System.out.println("No hay jugadores disponibles para la posición: " + posicion);
        } else {
           
            eleccion(Jugadores_Temporales, posicion);
        }
    

    }

    void AñadirJugador_DC(Jugador jugador){
        this.DC.clear();
        this.DC.add(jugador);
    }


    //Extremo Izquierdo

    void AñadirJugador_EI(Jugador jugador){
        this.EI.clear();
        this.EI.add(jugador);
           
        }
    




    //Extremo derecho

    void AñadirJugador_ED(Jugador jugador){
        this.ED.clear();
        this.ED.add(jugador);
        
    }

    //MedioCentroOfensivo MCO

    void AñadirJugador_MCO(Jugador jugador){
        this.MCO.clear();
        this.MCO.add(jugador);
        
    }
    

    // Medio centro Izquiero MCI

    void AñadirJugador_MCI(Jugador jugador){
        this.MCI.clear();
        this.MCI.add(jugador);
        
    }
   

    //Medio centro Derecho MCD

    void AñadirJugador_MCD(Jugador jugador){
        this.MCD.clear();
        this.MCD.add(jugador);
        
        
    }
  

    //Lateral Izquierdo LI

    void AñadirJugador_Li(Jugador jugador){
        this.Li.clear();
        this.Li.add(jugador);
        
    }
   

    //Lateral Derecho LD

    void AñadirJugador_LD(Jugador jugador){
        this.LD.clear();
        this.LD.add(jugador);
      
       
    }
   

    //Defensa central 1 DFC_1

    void AñadirJugador_DFC_1(Jugador jugador){
        this.DFC_1.clear();
        this.DFC_1.add(jugador);
        
        
    }
    
    //Defensa central 2 DFC_2

    void AñadirJugador_DFC_2(Jugador jugador){
        this.DFC_2.clear();
        this.DFC_2.add(jugador);
        
    }
    
    
    //Portero 

    void AñadirJugador_Por(Jugador jugador){
        this.Por.clear();
        this.Por.add(jugador);
        
    }
    

}

