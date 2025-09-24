package fantasy;

import java.util.ArrayList;
import java.util.List;

public class Sobre {

    private String Nombre;
    private int Precio;
    private int Cantidad_Jugadores;
    List <Jugador> Jugadores ;

    Sobre(String Nombre, int Precio , int Cantidad_Jugadores){
        this.Nombre=Nombre;
        this.Precio= Precio;
        this.Cantidad_Jugadores= Cantidad_Jugadores;
        Jugadores = new ArrayList<>();
    }

    void AbrirSobreComun(Sobre sobre, int Cantidad_Jugadores){
        System.out.println("Abriendo Sobre");

        List <Jugador> JugadoresComunes = new ArrayList<>();
        String Comun = "Común";

        for (Jugador jugadores : Main.Jugadores_Liga){
            if(jugadores.getRareza().equals(Comun)){
                JugadoresComunes.add(jugadores);
            }

        }
        Equipo TuEquipo = Main.Equipos_Liga.get(19); // TuEquipo Siempre Va a ser el ultimo de la lista
        for (int i = 0; i < Cantidad_Jugadores; i++) {
            int random1 = (int) (Math.random() * JugadoresComunes.size());

            Jugador JugadorTocado = JugadoresComunes.get(random1-1);
            TuEquipo.Jugadores.add(JugadorTocado);
            System.out.println("Te ha tocado"+ JugadorTocado.getNombre() + " " + JugadorTocado.getRareza());
        }

    }
    void AbrirSobreRaro(Sobre sobre, int Cantidad_Jugadores){
        System.out.println("Abriendo Sobre Raro");
    
        List<Jugador> JugadoresRaros = new ArrayList<>();
        String Raro = "Raro";
    
        for (Jugador jugadores : Main.Jugadores_Liga) {
            if (jugadores.getRareza().equals(Raro)) {
                JugadoresRaros.add(jugadores);
            }
        }
    
        Equipo TuEquipo = Main.Equipos_Liga.get(19); // TuEquipo Siempre Va a ser el último de la lista
        for (int i = 0; i < Cantidad_Jugadores; i++) {
            int random1 = (int) (Math.random() * JugadoresRaros.size());
    
            Jugador JugadorTocado = JugadoresRaros.get(random1);
            TuEquipo.Jugadores.add(JugadorTocado);
            System.out.println("Te ha tocado " + JugadorTocado.getNombre() + " " + JugadorTocado.getRareza());
        }
    }
    void AbrirSobreEpico(Sobre sobre, int Cantidad_Jugadores){
        System.out.println("Abriendo Sobre Épico");
    
        List<Jugador> JugadoresEpicos = new ArrayList<>();
        String Epico = "Épico";
    
        for (Jugador jugadores : Main.Jugadores_Liga) {
            if (jugadores.getRareza().equals(Epico)) {
                JugadoresEpicos.add(jugadores);
            }
        }
    
        Equipo TuEquipo = Main.Equipos_Liga.get(19); // TuEquipo Siempre Va a ser el último de la lista
        for (int i = 0; i < Cantidad_Jugadores; i++) {
            int random1 = (int) (Math.random() * JugadoresEpicos.size());
    
            Jugador JugadorTocado = JugadoresEpicos.get(random1);
            TuEquipo.Jugadores.add(JugadorTocado);
            System.out.println("Te ha tocado " + JugadorTocado.getNombre() + " " + JugadorTocado.getRareza());
        }
    }
    void AbrirSobreLegendario(Sobre sobre, int Cantidad_Jugadores){
        System.out.println("Abriendo Sobre Legendario");
    
        List<Jugador> JugadoresLegendarios = new ArrayList<>();
        String Legendario = "Legendario";

        List<Jugador> Jugadores_Liga = new ArrayList<>(Main.Jugadores_Liga);
    
        for (Jugador jugadores : Jugadores_Liga) {
            if (jugadores.getRareza().equals(Legendario)) {
                JugadoresLegendarios.add(jugadores);
            }
        }
    
        Equipo TuEquipo = Main.Equipos_Liga.get(19); // TuEquipo Siempre Va a ser el último de la lista
        for (int i = 0; i < Cantidad_Jugadores; i++) {
            int random1 = (int) (Math.random() * JugadoresLegendarios.size());
    
            Jugador JugadorTocado = JugadoresLegendarios.get(random1);
            TuEquipo.Jugadores.add(JugadorTocado);
            System.out.println("Te ha tocado " + JugadorTocado.getNombre() + " " + JugadorTocado.getRareza());
        }
    }
    





    
   
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public int getPrecio() {
        return Precio;
    }
    public void setPrecio(int precio) {
        Precio = precio;
    }
    public int getCantidad_Jugadores() {
        return Cantidad_Jugadores;
    }
    public void setCantidad_Jugadores(int cantidad_Jugadores) {
        Cantidad_Jugadores = cantidad_Jugadores;
    } 

    
}
