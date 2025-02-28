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

    public Equipo(){}

    public Equipo(String Nombre,int Estadistica_General,int Estadistica_Ataque,int Estadistica_Defensa) {
        this.Nombre = Nombre;
        this.Estadistica_General = Estadistica_General;
        this.Estadistica_Ataque = Estadistica_Ataque;
        this.Estadistica_Defensa = Estadistica_Defensa;
        this.Jugadores = new ArrayList<>();
        this.Goles_Marcados=0;
        this.Goles_Recibidos=0;
    }

    // Void Crear Equipo 
    public void Crear_Equipo(){
        Scanner n = new Scanner(System.in);
        Equipo TuEquipo = new Equipo();
        
        if (Main.Equipos_Liga.size() < 20) {
            System.out.println("Hola , Bienvenido a la liga de Futbol");
            System.out.println("¿Cual es el nombre de tu equipo?");
            String nombre = n.nextLine();
            TuEquipo.setNombre(nombre);


        }

    }
    void CalcularEstadisticas(Equipo TuEquipo){  //Calcula todas las estadisticas de TUEQUIPO

        int General = 0;
        int Media = 0;
        int Defensa = 0;
        int Ataque = 0;
        int MediaA= 0;
        int MediaD = 0;

        for (Jugador jugadores : TuEquipo.Jugadores){

            General = jugadores.getEstadistica_General();
            Defensa = jugadores.getEstadistica_Defensa();
            Ataque = jugadores.getEstadistica_Ataque();
            
            Media = General + Media;
            MediaA = Ataque + MediaA;
            MediaD = Defensa + MediaD;

        }
        Media = Media / TuEquipo.Jugadores.size();
        TuEquipo.setEstadistica_General(Media);
        MediaA = MediaA / TuEquipo.Jugadores.size();
        TuEquipo.setEstadistica_Ataque(MediaA);
        MediaD = MediaD / TuEquipo.Jugadores.size();
        TuEquipo.setEstadistica_Defensa(MediaD); 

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
    // TO STRING


    
    
        
}