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
    public void SimularPartido(Equipo Equipo1, Equipo Equipo2) {
        // Calcular ocasiones de gol para el equipo local
        double OcasionesLocal = (Equipo1.getEstadistica_Ataque() - Equipo2.getEstadistica_Defensa()) / 2;
        if (OcasionesLocal <= 0) {
            OcasionesLocal = 5;
        }
        OcasionesLocal = randomizdor(OcasionesLocal);
    
        // Calcular goles del equipo local
        double ProbabilidadGolLocal = calcularProbabilidadGol(Equipo1.getEstadistica_Ataque(), Equipo2.getEstadistica_Defensa(), Equipo2.getEstadistica_Ataque(), Equipo1.getEstadistica_Defensa());
        double LambdaLocal = Math.min(OcasionesLocal * ProbabilidadGolLocal, 4.5);  // Evitar valores excesivos
        int ResultadoLocal = generarGolesPoisson(LambdaLocal);
        
        //Sumar goles al equipo ESTADISTICA PARA VER EN LA CLASIFICACION
        int Goles_Actuales_Equipo1 = Equipo1.getGoles_Marcados();
        Equipo1.setGoles_Marcados(Goles_Actuales_Equipo1 + ResultadoLocal);
        
        //Sumar goles recibidos al otro EQUIPO ESTADISTICA PARA VER EN LA CLASIFICACION
        int Goles_Recibidos_Equipo2 = Equipo2.getGoles_Recibidos();
        Equipo2.setGoles_Recibidos(Goles_Recibidos_Equipo2 + ResultadoLocal);

        // Calcular ocasiones de gol para el equipo visitante
        double OcasionesVisitante = (Equipo2.getEstadistica_Ataque() - Equipo1.getEstadistica_Defensa()) / 2;
        if (OcasionesVisitante <= 0) {
            OcasionesVisitante = 5;
        }
        OcasionesVisitante = randomizdor(OcasionesVisitante);
    
        // Calcular goles del equipo visitante
        double ProbabilidadGolVisitante = calcularProbabilidadGol(Equipo2.getEstadistica_Ataque(), Equipo1.getEstadistica_Defensa(), Equipo1.getEstadistica_Ataque(), Equipo2.getEstadistica_Defensa());
        double LambdaVisitante = Math.min(OcasionesVisitante * ProbabilidadGolVisitante, 4.5);
        int ResultadoVisitante = generarGolesPoisson(LambdaVisitante);

        // SUMAR PUNTOS Y DINERO AL EQUIPO QUE GANA PARA ESTADISTICA
        if(ResultadoLocal>ResultadoVisitante){
            int Puntos_Liga = Equipo1.getPuntos_Liga();
            Equipo1.setPuntos_Liga(Puntos_Liga+3);
            int Dinero_Liga = Equipo1.getDinero();
            Equipo1.setDinero(Dinero_Liga+1000);
        }
        else if(ResultadoLocal==ResultadoVisitante){
            int Puntos_Liga1 = Equipo1.getPuntos_Liga();
            int Puntos_Liga2 = Equipo2.getPuntos_Liga();
            Equipo1.setPuntos_Liga(Puntos_Liga1+1);
            Equipo2.setPuntos_Liga(Puntos_Liga2+1);
            int Dinero_Liga1 = Equipo1.getDinero();
            int Dinero_Liga2 = Equipo2.getDinero();
            Equipo1.setDinero(Dinero_Liga1+250);
            Equipo2.setDinero(Dinero_Liga2+250);
        }
        else if (ResultadoLocal<ResultadoVisitante){
            int Puntos_Liga = Equipo2.getPuntos_Liga();
            Equipo2.setPuntos_Liga(Puntos_Liga+3);
            int Dinero_Liga = Equipo2.getDinero();
            Equipo2.setDinero(Dinero_Liga+1000);
        }

        // Sumar goles al equipo ESTADISTICA PARA VER EN LA CLASIFICACION
        int Goles_Actuales_Equipo2 = Equipo2.getGoles_Marcados();
        Equipo2.setGoles_Marcados(Goles_Actuales_Equipo2 + ResultadoVisitante);
        //Sumar goles recibidos al otro EQUIPO ESTADISTICA PARA VER EN LA CLASIFICACION
        int Goles_Recibidos_Equipo1 = Equipo1.getGoles_Recibidos();
        Equipo1.setGoles_Recibidos(Goles_Recibidos_Equipo1 + ResultadoVisitante);

        
    
        // Mostrar resultado del partido
        System.out.println("\n===== RESULTADO DEL PARTIDO =====");
        System.out.println(Equipo1.getNombre() + " Local " + ResultadoLocal + " - " + ResultadoVisitante + " " + Equipo2.getNombre() + " Visitante");
    }
    
    // Método mejorado para calcular la probabilidad de marcar en una ocasión
    public double calcularProbabilidadGol(double ataqueEquipo, double defensaRival, double ataqueRival, double defensaEquipo) {
        double ataqueVsDefensa = ataqueEquipo / (defensaRival + 1);
        double ataqueRivalVsDefensa = ataqueRival / (defensaEquipo + 1);
        return Math.min(0.9, Math.max(0.1, ataqueVsDefensa / (1 + ataqueVsDefensa + ataqueRivalVsDefensa)));
    }
    
    // Método para generar goles según la distribución de Poisson
    public int generarGolesPoisson(double lambda) {
        Random random = new Random();
        double limite = Math.exp(-lambda);
        double p = 1.0;
        int goles = 0;
    
        while (p > limite) {
            p *= random.nextDouble();
            goles++;
        }
    
        return Math.max(0, goles - 1); // No permitir goles negativos
    }
    
    // Método para aleatorizar el número de ocasiones dentro de un rango
    public double randomizdor(double ocasiones) {
        Random random = new Random();
        double min = ocasiones * 0.85;
        double max = ocasiones * 1.15;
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
