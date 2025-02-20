package fantasy;
public class Jugador {
    private String Nombre;
    private String Posicion;
    private int Goles;
    private int Amarillas;
    private int Rojas;
    private int Estadistica_General;
    private int Estadistica_Ataque;
    private int Estadistica_Defensa;
    private String Rareza;


    public Jugador(){}

    public  Jugador(String Nombre, String Posicion, int Estadistica_General,int Estadistica_Ataque,int Estadistica_Defensa, String Rareza){
        this.Nombre = Nombre;
        this.Posicion = Posicion;
        this.Estadistica_General = Estadistica_General;
        this.Estadistica_Ataque = Estadistica_Ataque;
        this.Estadistica_Defensa = Estadistica_Defensa;
        this.Rareza = Rareza;

    }

    void SumarGoles_Marcados(int Goles){
        this.Goles= this.Goles + Goles;
    }
    void SumarAmarillas(int Amarillas){
        this.Amarillas = this.Amarillas + Amarillas;
    }
    void SumarRojas(int Rojas){
        this.Rojas = this.Rojas + Rojas;
    }







    @Override
    public String toString() {
        return "Jugador [Nombre=" + Nombre + ", Posicion=" + Posicion + ", Estadistica_General=" + Estadistica_General
                + ", Estadistica_Ataque=" + Estadistica_Ataque + ", Estadistica_Defensa=" + Estadistica_Defensa
                + ", Rareza=" + Rareza + "]";
    }

    public int getGoles() {
        return Goles;
    }

    public void setGoles(int goles) {
        Goles = goles;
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

    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getPosicion() {
        return Posicion;
    }
    public void setPosicion(String posicion) {
        Posicion = posicion;
    }
    public int getEstadistica_General() {
        return Estadistica_General;
    }
    public void setEstadistica_General(int estadistica_General) {
        Estadistica_General = estadistica_General;
    }
    public int getEstadistica_Ataque() {
        return Estadistica_Ataque;
    }
    public void setEstadistica_Ataque(int estadistica_Ataque) {
        Estadistica_Ataque = estadistica_Ataque;
    }
    public int getEstadistica_Defensa() {
        return Estadistica_Defensa;
    }
    public void setEstadistica_Defensa(int estadistica_Defensa) {
        Estadistica_Defensa = estadistica_Defensa;
    }
    public String getRareza() {
        return Rareza;
    }
    public void setRareza(String rareza) {
        Rareza = rareza;
    }

    
}
