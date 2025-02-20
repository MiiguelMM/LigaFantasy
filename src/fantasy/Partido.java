package fantasy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Partido {
    List<Equipo> Equipos = new ArrayList<>();
    private int Resultado_Local;
    private int Resultado_Visitante;

    Partido(){}

    public int getResultado_Local() {
        return Resultado_Local;
    }

    //Simular Partido
    public void SimularPartido(Equipo Equipo1 , Equipo Equipo2){
        Equipo1.getEstadistica_Defensa();
        Equipo1.getEstadistica_Ataque();
        Equipo2.getEstadistica_Defensa();
        Equipo2.getEstadistica_Ataque();

        // 10 ocasiones - pasa por Random - 14 ocasiones max y como min 6  - Metodo que reciba por paramatro Estadistica de ataque del Equipo1 y segun eso calcule la probabilidad de marcar esa ocasion.
        double Ocasiones;
        Ocasiones = Equipo1.getEstadistica_Ataque()-Equipo2.getEstadistica_Defensa();   
        if (Ocasiones == 0){
            Ocasiones = 10;
        }
        //Randomizar las ocasiones
        Ocasiones = randomizdor(Ocasiones);
        //Simular cada ocasion
        for (int i = 0; i < Ocasiones; i++) {

            
        }


    }
      public static double randomizdor(double ocasiones) {
        Random random = new Random();
        double min = ocasiones * 0.7;  // 70% del valor original
        double max = ocasiones * 1.3;  // 130% del valor original
        return min + (max - min) * random.nextDouble();
    }



    @Override
    public String toString() {
        return "Partido [Equipos=" + Equipos + ", Resultado_Local=" + Resultado_Local + ", Resultado_Visitante="
                + Resultado_Visitante + "]";
    }

    public void setResultado_Local(int resultado_Local) {
        Resultado_Local = resultado_Local;
    }

    public int getResultado_Visitante() {
        return Resultado_Visitante;
    }

    public void setResultado_Visitante(int resultado_Visitante) {
        Resultado_Visitante = resultado_Visitante;
    }


}
