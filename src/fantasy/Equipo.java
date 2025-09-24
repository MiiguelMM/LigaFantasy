package fantasy;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Equipo{
    private String Nombre;
    private int Goles_Marcados;
    private int Goles_Recibidos;
    private int Amarillas;
    private int Rojas;
    private double Estadistica_General;
    private double Estadistica_Ataque;
    private double Estadistica_Defensa;
    Alineacion alineacion_elegida;
    private int Puntos_Liga;
    private int Dinero;
    private int Partidos_Ganados;
    private int Partidos_Empatados;
    private int Partidos_Perdidos;
    List<Jugador> Jugadores;

    public Equipo(){
        this.Jugadores = new ArrayList<>(); 
        this.alineacion_elegida = new Alineacion();
    }

    public Equipo(String Nombre,int Estadistica_General,int Estadistica_Ataque,int Estadistica_Defensa) {
        this.Nombre = Nombre;
        this.Estadistica_General = Estadistica_General;
        this.Estadistica_Ataque = Estadistica_Ataque;
        this.Estadistica_Defensa = Estadistica_Defensa;
        this.Jugadores = new ArrayList<>();
        this.alineacion_elegida = new Alineacion();
        this.Goles_Marcados=0;
        this.Goles_Recibidos=0;
    }
    void CambiarAlineacion() {
        Scanner n = new Scanner(System.in);
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String BRIGHT_WHITE = "\u001B[97m";
        final String CYAN = "\u001B[36m";

        // Encabezado para la alineación
        System.out.println(BLUE + "===========================================" + RESET);
        System.out.println(BRIGHT_WHITE + "      Actualmente tienes la alineación      " + RESET);
        System.out.println(BLUE + "===========================================" + RESET);

        // Acceso a los jugadores de la alineación
        Equipo TuEquipo = Main.Equipos_Liga.get(19);

        // Mostrar las posiciones y jugadores
        System.out.println(YELLOW + "Delantero Centro (DC): " + RESET + TuEquipo.alineacion_elegida.DC.get(0).getNombre());
        System.out.println(YELLOW + "Extremo Izquierdo (EI): " + RESET + TuEquipo.alineacion_elegida.EI.get(0).getNombre());
        System.out.println(YELLOW + "Extremo Derecho (ED): " + RESET + TuEquipo.alineacion_elegida.ED.get(0).getNombre());
        System.out.println(YELLOW + "Medio Centro Ofensivo (MCO): " + RESET + TuEquipo.alineacion_elegida.MCO.get(0).getNombre());
        System.out.println(YELLOW + "Medio Centro Izquierdo (MCI): " + RESET + TuEquipo.alineacion_elegida.MCI.get(0).getNombre());
        System.out.println(YELLOW + "Medio Centro Defensivo (MCD): " + RESET + TuEquipo.alineacion_elegida.MCD.get(0).getNombre());
        System.out.println(YELLOW + "Lateral Izquierdo (LI): " + RESET + TuEquipo.alineacion_elegida.Li.get(0).getNombre());
        System.out.println(YELLOW + "Lateral Derecho (LD): " + RESET + TuEquipo.alineacion_elegida.LD.get(0).getNombre());
        System.out.println(YELLOW + "Defensa Central 1 (DFC_1): " + RESET + TuEquipo.alineacion_elegida.DFC_1.get(0).getNombre());
        System.out.println(YELLOW + "Defensa Central 2 (DFC_2): " + RESET + TuEquipo.alineacion_elegida.DFC_2.get(0).getNombre());
        System.out.println(YELLOW + "Portero (POR): " + RESET + TuEquipo.alineacion_elegida.Por.get(0).getNombre());
        System.out.println("");

      
        
        
        
        
        System.out.println(BLUE + "=============================================" + RESET);
        System.out.println(CYAN + "            Cambiar Posición de Jugador      " + RESET);
        System.out.println(BLUE + "=============================================" + RESET);
        System.out.println(BRIGHT_WHITE + "Seleccione la posición que deseas cambiar:" + RESET);
        System.out.println();
        
        System.out.println(YELLOW + "1. Delantero Centro (DC)" + RESET);
        System.out.println(YELLOW + "2. Extremo Izquierdo (EI)" + RESET);
        System.out.println(YELLOW + "3. Extremo Derecho (ED)" + RESET);
        System.out.println(YELLOW + "4. Medio Centro Ofensivo (MCO)" + RESET);
        System.out.println(YELLOW + "5. Medio Centro Izquierdo (MCI)" + RESET);
        System.out.println(YELLOW + "6. Medio Centro Defensivo (MCD)" + RESET);
        System.out.println(YELLOW + "7. Lateral Izquierdo (LI)" + RESET);
        System.out.println(YELLOW + "8. Lateral Derecho (LD)" + RESET);
        System.out.println(YELLOW + "9. Defensa Central 1 (DFC_1)" + RESET);
        System.out.println(YELLOW + "10. Defensa Central 2 (DFC_2)" + RESET);
        System.out.println(YELLOW + "11. Portero (POR)" + RESET);
        
        System.out.println();
        System.out.println(BLUE + "=============================================" + RESET);

        
        int opcionPos = n.nextInt();
        
        
        String posicion = "";

        switch (opcionPos) {
            case 1:
            posicion = "Delantero Centro";
            break;
            case 2:
            posicion = "Extremo Izquierdo";
            break;
            case 3:
            posicion = "Extremo Derecho";
            break;
            case 4:
            posicion = "Centrocampista Ofensivo";
            break;
            case 5:
            posicion = "Centrocampista";
            break;
            case 6:
            posicion = "Centrocampista Defensivo";
            break;
            case 7:
            posicion = "Lateral Izquierdo";
            break;
            case 8:
            posicion = "Lateral Derecho";
            break;
            case 9:
            posicion = "Central Derecho";
            break;
            case 10:
            posicion = "Central Izquierdo";
            break;
            case 11:
            posicion = "Portero";
            break;
            
            default:
            System.out.println("Opción no válida");
            break;
            
        }
        
        alineacion_elegida.AñadirJugador(posicion);
        }
    
    
        void VerJugadores(List <Jugador> TuEquipo) {
            int i = 0;
        
            for (Jugador jugador : TuEquipo) {
                i++;
                System.out.println(i+" "+jugador.getNombre() + " | " + jugador.getPosicion() + " |  Media: " + jugador.getEstadistica_General());
            }
            System.out.println(" ");
        }

        void VerJugadores(Equipo TuEquipo) {
            int i = 0;
        
            for (Jugador jugador : TuEquipo.Jugadores) {
                i++;
                System.out.println(i+" "+jugador.getNombre() + " | " + jugador.getPosicion() + " |  Media: " + jugador.getEstadistica_General());
            }
            System.out.println(" ");
        }
        public boolean Crear_Equipo() {
            Scanner n = new Scanner(System.in);
            Equipo TuEquipo = new Equipo();
        
            final String RESET = "\u001B[0m";
            final String BLUE = "\u001B[34m";
            final String GREEN = "\u001B[32m";
            final String BRIGHT_WHITE = "\u001B[97m";

            // Encabezado del programa con formato y colores
            System.out.println(BLUE + "===========================================" + RESET);
            System.out.println(GREEN + "     ¡Bienvenido a la Liga de Fútbol!     " + RESET);
            System.out.println(BLUE + "===========================================" + RESET);
            System.out.println();
            System.out.print(BRIGHT_WHITE + "Ingresa el nombre de tu equipo: " + RESET);

                    
            String nombre = n.nextLine();
            TuEquipo.setNombre(nombre);
            TuEquipo.setDinero(3000);
            
            // Añadir el equipo a la lista global
            Main.Equipos_Liga.add(TuEquipo);
        
            // Añadir 11 jugadores a las posiciones correspondientes
            Jugador jugador1 = Main.Jugadores_Liga.get(0); // DC
            TuEquipo.alineacion_elegida.AñadirJugador_DC(jugador1);
            TuEquipo.AñadirJugador(jugador1);
        
            Jugador jugador2 = Main.Jugadores_Liga.get(1); // EI
            TuEquipo.alineacion_elegida.AñadirJugador_EI(jugador2);
            TuEquipo.AñadirJugador(jugador2);
        
            Jugador jugador3 = Main.Jugadores_Liga.get(2); // ED
            TuEquipo.alineacion_elegida.AñadirJugador_ED(jugador3);
            TuEquipo.AñadirJugador(jugador3);
        
            Jugador jugador4 = Main.Jugadores_Liga.get(3); // MCO
            TuEquipo.alineacion_elegida.AñadirJugador_MCO(jugador4);
            TuEquipo.AñadirJugador(jugador4);
        
            Jugador jugador5 = Main.Jugadores_Liga.get(4); // MCI
            TuEquipo.alineacion_elegida.AñadirJugador_MCI(jugador5);
            TuEquipo.AñadirJugador(jugador5);
        
            Jugador jugador6 = Main.Jugadores_Liga.get(5); // MCD
            TuEquipo.alineacion_elegida.AñadirJugador_MCD(jugador6);
            TuEquipo.AñadirJugador(jugador6);
        
            Jugador jugador7 = Main.Jugadores_Liga.get(6); // Li
            TuEquipo.alineacion_elegida.AñadirJugador_Li(jugador7);
            TuEquipo.AñadirJugador(jugador7);
        
            Jugador jugador8 = Main.Jugadores_Liga.get(7); // LD
            TuEquipo.alineacion_elegida.AñadirJugador_LD(jugador8);
            TuEquipo.AñadirJugador(jugador8);
        
            Jugador jugador9 = Main.Jugadores_Liga.get(8); // DFC_1
            TuEquipo.alineacion_elegida.AñadirJugador_DFC_1(jugador9);
            TuEquipo.AñadirJugador(jugador9);
        
            Jugador jugador10 = Main.Jugadores_Liga.get(9); // DFC_2
            TuEquipo.alineacion_elegida.AñadirJugador_DFC_2(jugador10);
            TuEquipo.AñadirJugador(jugador10);
        
            Jugador jugador11 = Main.Jugadores_Liga.get(10); // Por
            TuEquipo.alineacion_elegida.AñadirJugador_Por(jugador11);
            TuEquipo.AñadirJugador(jugador11);
        
            return true;
        }
        void CalcularEstadisticas(Equipo equipo) {
            
            int totalGeneral = 0;
            int totalAtaque = 0;
            int totalDefensa = 0;
        
            // Delantero Centro (DC)
            totalGeneral += equipo.alineacion_elegida.DC.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.DC.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.DC.get(0).getEstadistica_Defensa();
        
            // Extremo Izquierdo (EI)
            totalGeneral += equipo.alineacion_elegida.EI.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.EI.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.EI.get(0).getEstadistica_Defensa();
        
            // Extremo Derecho (ED)
            totalGeneral += equipo.alineacion_elegida.ED.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.ED.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.ED.get(0).getEstadistica_Defensa();
        
            // Medio Centro Ofensivo (MCO)
            totalGeneral += equipo.alineacion_elegida.MCO.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.MCO.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.MCO.get(0).getEstadistica_Defensa();
        
            // Medio Centro Izquierdo (MCI)
            totalGeneral += equipo.alineacion_elegida.MCI.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.MCI.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.MCI.get(0).getEstadistica_Defensa();
        
            // Medio Centro Defensivo (MCD)
            totalGeneral += equipo.alineacion_elegida.MCD.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.MCD.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.MCD.get(0).getEstadistica_Defensa();
        
            // Lateral Izquierdo (Li)
            totalGeneral += equipo.alineacion_elegida.Li.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.Li.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.Li.get(0).getEstadistica_Defensa();
        
            // Lateral Derecho (LD)
            totalGeneral += equipo.alineacion_elegida.LD.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.LD.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.LD.get(0).getEstadistica_Defensa();
        
            // Defensa Central 1 (DFC_1)
            totalGeneral += equipo.alineacion_elegida.DFC_1.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.DFC_1.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.DFC_1.get(0).getEstadistica_Defensa();
        
            // Defensa Central 2 (DFC_2)
            totalGeneral += equipo.alineacion_elegida.DFC_2.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.DFC_2.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.DFC_2.get(0).getEstadistica_Defensa();
        
            // Portero (Por)
            totalGeneral += equipo.alineacion_elegida.Por.get(0).getEstadistica_General();
            totalAtaque += equipo.alineacion_elegida.Por.get(0).getEstadistica_Ataque();
            totalDefensa += equipo.alineacion_elegida.Por.get(0).getEstadistica_Defensa();
        
            // Calcular promedios (11 jugadores)
            equipo.Estadistica_General = totalGeneral / 11;
            equipo.Estadistica_Ataque = totalAtaque / 11;
            equipo.Estadistica_Defensa = totalDefensa / 11;
        
        }

    void AñadirJugador(Jugador jugador_nuevo) {
        Jugadores.add(jugador_nuevo);
    }
    public int getPartidos_Ganados() {
        return Partidos_Ganados;
    }

    public void setPartidos_Ganados(int partidos_Ganados) {
        Partidos_Ganados = partidos_Ganados;
    }

    public int getPartidos_Empatados() {
        return Partidos_Empatados;
    }

    public void setPartidos_Empatados(int partidos_Empatados) {
        Partidos_Empatados = partidos_Empatados;
    }

    public int getPartidos_Perdidos() {
        return Partidos_Perdidos;
    }

    public void setPartidos_Perdidos(int partidos_Perdidos) {
        Partidos_Perdidos = partidos_Perdidos;
    }

    void QuitarJugador(Jugador jugador){
        Jugadores.remove(jugador);
    }
    void SumaDinero(int Dinero){
        this.Dinero += Dinero;
    }
    void RestarDinero(int Dinero){
        this.Dinero -= Dinero;
    }
    // HACER LOS CALCULOS DE ESTADISTICA
    void SumarGoles_Marcados(int Goles){
        this.Goles_Marcados= this.Goles_Marcados + Goles;
    }
    void SumarGoles_En_Contra(int Goles){
        this.Goles_Recibidos = this.Goles_Recibidos + Goles;
    }
    void SumarAmarillas(int Amarillas){
        this.Amarillas = this.Amarillas + Amarillas;
    }
    void SumarRojas(int Rojas){
        this.Rojas = this.Rojas + Rojas;
    }


    // GETTERS y SETTERS
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getGoles_Marcados() {
        return Goles_Marcados;
    }

    public void setGoles_Marcados(int goles_Marcados) {
        Goles_Marcados = goles_Marcados;
    }

    public int getGoles_Recibidos() {
        return Goles_Recibidos;
    }

    public void setGoles_Recibidos(int goles_Recibidos) {
        Goles_Recibidos = goles_Recibidos;
    }

    public int getAmarillas() {
        return Amarillas;
    }

    public void setAmarillas(int amarillas) {
        Amarillas = amarillas;
    }

    public int getRojas() {
        return Rojas;
    }

    public void setRojas(int rojas) {
        Rojas = rojas;
    }

   

    public void setEstadistica_General(int estadistica_General) {
        Estadistica_General = estadistica_General;
    }

   

    public void setEstadistica_General(double estadistica_General) {
        Estadistica_General = estadistica_General;
    }

    public void setEstadistica_Ataque(double estadistica_Ataque) {
        Estadistica_Ataque = estadistica_Ataque;
    }

    public void setEstadistica_Defensa(double estadistica_Defensa) {
        Estadistica_Defensa = estadistica_Defensa;
    }

    public void setEstadistica_Ataque(int estadistica_Ataque) {
        Estadistica_Ataque = estadistica_Ataque;
    }

   
    public void setEstadistica_Defensa(int estadistica_Defensa) {
        Estadistica_Defensa = estadistica_Defensa;
    }

    public double getEstadistica_General() {
        return Estadistica_General;
    }

    public double getEstadistica_Ataque() {
        return Estadistica_Ataque;
    }

    public double getEstadistica_Defensa() {
        return Estadistica_Defensa;
    }

    public int getPuntos_Liga() {
        return Puntos_Liga;
    }

    public void setPuntos_Liga(int puntos_Liga) {
        Puntos_Liga = puntos_Liga;
    }

    public int getDinero() {
        return Dinero;
    }

    public void setDinero(int dinero) {
        Dinero = dinero;
    }
    
}