package fantasy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Partido {
    List<Equipo> Equipos = new ArrayList<>();
    private int Resultado_Local;
    private int Resultado_Visitante;

    Partido() {}

    // Método para normalizar estadísticas entre 0.1 y 1.0
    private double normalizar(double value) {
        return 0.1 + (value / 100.0) * 0.9;
    }

    
    public void SimularPartido(Equipo Equipo1, Equipo Equipo2) {
        // Normalizar estadísticas
        double ataqueLocal = normalizar(Equipo1.getEstadistica_Ataque());
        double defensaLocal = normalizar(Equipo1.getEstadistica_Defensa());
        double ataqueVisitante = normalizar(Equipo2.getEstadistica_Ataque());
        double defensaVisitante = normalizar(Equipo2.getEstadistica_Defensa());

        // 1. Calcular ocasiones de gol para el equipo local
        double OcasionesLocal = 8.0 + (ataqueLocal * 12.0) - (defensaVisitante * 10.0);
        OcasionesLocal = Math.max(3.0, OcasionesLocal); // Mínimo 3 ocasiones
        OcasionesLocal = randomizador(OcasionesLocal);
        
        // 2. Calcular goles del equipo local
        double ProbabilidadGolLocal = calcularProbabilidadGol(Equipo1.getEstadistica_Ataque(), Equipo2.getEstadistica_Defensa());
        double LambdaLocal = OcasionesLocal * ProbabilidadGolLocal;
        int ResultadoLocal = generarGolesPoisson(LambdaLocal);

        // 3. Calcular ocasiones de gol para el equipo visitante
        double OcasionesVisitante = 8.0 + (ataqueVisitante * 12.0) - (defensaLocal * 10.0);
        OcasionesVisitante = Math.max(3.0, OcasionesVisitante); // Mínimo 3 ocasiones
        OcasionesVisitante = randomizador(OcasionesVisitante);
        
        // 4. Calcular goles del equipo visitante
        double ProbabilidadGolVisitante = calcularProbabilidadGol(Equipo2.getEstadistica_Ataque(), Equipo1.getEstadistica_Defensa());
        double LambdaVisitante = OcasionesVisitante * ProbabilidadGolVisitante;
        int ResultadoVisitante = generarGolesPoisson(LambdaVisitante);

        // Actualizar estadísticas de los equipos
        actualizarEstadisticas(Equipo1, Equipo2, ResultadoLocal, ResultadoVisitante);

        // Mostrar resultado
        mostrarResultado(Equipo1, Equipo2, ResultadoLocal, ResultadoVisitante);
    }

    private double calcularProbabilidadGol(double ataque, double defensa) {
        double ataqueNorm = normalizar(ataque);
        double defensaNorm = normalizar(defensa);
        return Math.min(0.7, Math.max(0.1, 0.1 + (0.6 * (ataqueNorm / (ataqueNorm + defensaNorm)))));
    }

    private int generarGolesPoisson(double lambda) {
        Random random = new Random();
        double L = Math.exp(-lambda);
        int k = 0;
        double p = 1.0;

        do {
            k++;
            p *= random.nextDouble();
        } while (p > L);

        return Math.max(0, k - 1);
    }

    private double randomizador(double valorBase) {
        Random random = new Random();
        double variacion = 0.15 * valorBase;
        return Math.max(1.0, valorBase + (random.nextDouble() * 2 * variacion - variacion));
    }

    private void actualizarEstadisticas(Equipo local, Equipo visitante, int golesLocal, int golesVisitante) {
        // Actualizar goles
        local.setGoles_Marcados(local.getGoles_Marcados() + golesLocal);
        local.setGoles_Recibidos(local.getGoles_Recibidos() + golesVisitante);
        visitante.setGoles_Marcados(visitante.getGoles_Marcados() + golesVisitante);
        visitante.setGoles_Recibidos(visitante.getGoles_Recibidos() + golesLocal);

        // Actualizar puntos y resultados
        if (golesLocal > golesVisitante) {
            local.setPuntos_Liga(local.getPuntos_Liga() + 3);
            local.setPartidos_Ganados(local.getPartidos_Ganados() + 1);
            visitante.setPartidos_Perdidos(visitante.getPartidos_Perdidos() + 1);
            local.setDinero(local.getDinero() + 1000);
        } else if (golesLocal < golesVisitante) {
            visitante.setPuntos_Liga(visitante.getPuntos_Liga() + 3);
            visitante.setPartidos_Ganados(visitante.getPartidos_Ganados() + 1);
            local.setPartidos_Perdidos(local.getPartidos_Perdidos() + 1);
            visitante.setDinero(visitante.getDinero() + 1000);
        } else {
            local.setPuntos_Liga(local.getPuntos_Liga() + 1);
            visitante.setPuntos_Liga(visitante.getPuntos_Liga() + 1);
            local.setPartidos_Empatados(local.getPartidos_Empatados() + 1);
            visitante.setPartidos_Empatados(visitante.getPartidos_Empatados() + 1);
            local.setDinero(local.getDinero() + 250);
            visitante.setDinero(visitante.getDinero() + 250);
        }
    }

    void mostrarResultado(Equipo local, Equipo visitante, int golesLocal, int golesVisitante) {
        final String RESET = "\u001B[0m";
        final String CYAN = "\u001B[36m";
        final String YELLOW = "\u001B[33m";
    
        System.out.println(CYAN + "╔══════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + "║" + YELLOW + "            RESULTADO DEL PARTIDO             " + CYAN + "║" + RESET);
        System.out.println(CYAN + "╠══════════════════════════════════════════════╣" + RESET);
        System.out.printf(YELLOW + "║ Local: %-15s │ Goles: %-2d           %n", local.getNombre(), golesLocal);
        System.out.printf(YELLOW + "║ Visitante: %-12s│ Goles: %-2d        %n", visitante.getNombre(), golesVisitante);
        System.out.println(CYAN + "╚══════════════════════════════════════════════╝" + RESET);
    }
    // Getters y Setters
    public int getResultado_Local() { return Resultado_Local; }
    public void setResultado_Local(int resultado_Local) { Resultado_Local = resultado_Local; }
    public int getResultado_Visitante() { return Resultado_Visitante; }
    public void setResultado_Visitante(int resultado_Visitante) { Resultado_Visitante = resultado_Visitante; }

    @Override
    public String toString() {
        return "Partido [Equipos=" + Equipos + ", Resultado_Local=" + Resultado_Local + ", Resultado_Visitante="
                + Resultado_Visitante + "]";
    }
}