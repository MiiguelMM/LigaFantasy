package fantasy;

import java.util.ArrayList;
import java.util.List;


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
    List<Jugador> Jugadores;

    public Equipo(String Nombre,int Estadistica_General,int Estadistica_Ataque,int Estadistica_Defensa) {
        this.Nombre = Nombre;
        this.Estadistica_General = Estadistica_General;
        this.Estadistica_Ataque = Estadistica_Ataque;
        this.Estadistica_Defensa = Estadistica_Defensa;
        this.Jugadores = new ArrayList<>();
    }

    // Void Crear Equipo y Falta hacer constructor

    void AñadirJugador(Jugador jugador_nuevo) {
        Jugadores.add(jugador_nuevo);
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

    @Override
    public String toString() {
        return "Equipo [Nombre=" + Nombre + ", Goles_Marcados=" + Goles_Marcados + ", Goles_Recibidos="
                + Goles_Recibidos + ", Amarillas=" + Amarillas + ", Rojas=" + Rojas + ", Estadistica_General="
                + Estadistica_General + ", Estadistica_Ataque=" + Estadistica_Ataque + ", Estadistica_Defensa="
                + Estadistica_Defensa + ", Puntos_Liga=" + Puntos_Liga + ", Dinero=" + Dinero + "]";
    }
    
        
}