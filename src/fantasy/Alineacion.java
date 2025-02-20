package fantasy;

import java.util.ArrayList;
import java.util.List;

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

    //Delantero

    void AñadirJugador_DC(Jugador jugador){
        if(DC.size()<1){
        DC.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_DC(){
        if(DC.size()>0){
            DC.remove(DC.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }


    //Extremo Izquierdo

    void AñadirJugador_EI(Jugador jugador){
        if(EI.size()<1){
            DC.add(jugador);
            }
            else{
                System.out.println("Ya hay un jugador en esta posicion");
            }
        }
    void QuitarJugador_EI(){
        if(EI.size()>0){
            EI.remove(EI.size()-1);
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }




    //Extremo derecho

    void AñadirJugador_ED(Jugador jugador){
        if(ED.size()<1){
        ED.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_ED(){
        if(ED.size()>0){
            ED.remove(ED.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

    //MedioCentroOfensivo MCO

    void AñadirJugador_MCO(Jugador jugador){
        if(MCO.size()<1){
        MCO.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_MCO(){
        if(MCO.size()>0){
            MCO.remove(MCO.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

    // Medio centro Izquiero MCI

    void AñadirJugador_MCI(Jugador jugador){
        if(MCI.size()<1){
        MCI.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_MCI(){
        if(MCI.size()>0){
            MCI.remove(MCI.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

    //Medio centro Derecho MCD

    void AñadirJugador_MCD(Jugador jugador){
        if(MCD.size()<1){
        MCD.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_MCD(){
        if(MCD.size()>0){
            MCD.remove(MCD.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

    //Lateral Izquierdo LI

    void AñadirJugador_Li(Jugador jugador){
        if(Li.size()<1){
        Li.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_Li(){
        if(Li.size()>0){
            Li.remove(Li.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

    //Lateral Derecho LD

    void AñadirJugador_LD(Jugador jugador){
        if(LD.size()<1){
        LD.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_LD(){
        if(LD.size()>0){
            LD.remove(LD.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

    //Defensa central 1 DFC_1

    void AñadirJugador_DFC_1(Jugador jugador){
        if(DFC_1.size()<1){
        DFC_1.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_DFC_1(){
        if(DFC_1.size()>0){
            DFC_1.remove(DFC_1.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

    //Defensa central 2 DFC_2

    void AñadirJugador_DFC_2(Jugador jugador){
        if(DFC_2.size()<1){
        DFC_2.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_DFC_2(){
        if(DFC_2.size()>0){
            DFC_2.remove(DFC_2.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }
    
    //Portero 

    void AñadirJugador_Por(Jugador jugador){
        if(Por.size()<1){
        Por.add(jugador);
        }
        else{
            System.out.println("Ya hay un jugador en esta posicion");
        }
    }
    void QuitarJugador_Por(){
        if(Por.size()>0){
            Por.remove(Por.size()-1);
            System.out.println("Jugador eliminado, de esta posicion");
        }
        else{
            System.out.println("No hay jugadores en esta posicion");
        }
    }

}

